package com.xworkz.controller;

import com.xworkz.dto.StudentDto;
import org.apache.commons.io.IOUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
public class StudentController {

    private static final String FILE_DIRECTORY = "C:\\Users\\Admin\\Documents\\store";

    @GetMapping("/create")
    public ModelAndView showForm() {
        return new ModelAndView("validation", "student", new StudentDto());
    }

    @PostMapping("/create")
    public String submitForm(
            @Valid @ModelAttribute("student") StudentDto student,
            BindingResult result,
            Model model) {

        if (result.hasErrors() || student.getMultipartFile().isEmpty()) {
            return "validation";
        }

        try {
            String originalFileName = student.getMultipartFile().getOriginalFilename();
            String timeStampedName = System.currentTimeMillis() + "_" + originalFileName;
            Path path = Paths.get(FILE_DIRECTORY, timeStampedName);

            byte[] bytes = student.getMultipartFile().getBytes();
            Files.write(path, bytes);

            model.addAttribute("name", timeStampedName);
            model.addAttribute("student", student);

        } catch (IOException e) {
            model.addAttribute("error", "File upload failed. Please try again.");
            return "validation";
        }

        return "resp1";
    }

    @GetMapping("/download")
    public void download(@RequestParam("name") String fileName, HttpServletResponse response) {
        File file = new File(FILE_DIRECTORY, fileName);

        if (!file.exists()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try (InputStream inputStream = new BufferedInputStream(new FileInputStream(file));
             ServletOutputStream outputStream = response.getOutputStream()) {

            response.setContentType(Files.probeContentType(file.toPath()));
            response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");

            IOUtils.copy(inputStream, outputStream);
            response.flushBuffer();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @GetMapping("/uploadExcel")
    public String showExcelForm() {
        return "excelUpload";
    }

    @PostMapping("/uploadExcel")
    public String uploadExcel(@RequestParam("file") MultipartFile file, Model model) {

        String fileName = file.getOriginalFilename();

        if (file.isEmpty() || fileName == null ||
                !(fileName.endsWith(".xlsx") || fileName.endsWith(".xls"))) {
            model.addAttribute("error", "Invalid file type. Please upload an Excel (.xlsx or .xls) file.");
            return "excelUpload";
        }

        try {
            // Save Excel file locally
            String timeStampedName = System.currentTimeMillis() + "_" + fileName;
            Path filePath = Paths.get(FILE_DIRECTORY, timeStampedName);
            Files.write(filePath, file.getBytes());

            // Now process the file
            try (InputStream inputStream = new FileInputStream(filePath.toFile());
                 Workbook workbook = fileName.endsWith(".xlsx") ?
                         new XSSFWorkbook(inputStream) : new HSSFWorkbook(inputStream)) {

                Sheet sheet = workbook.getSheetAt(0);

                for (Row row : sheet) {
                    StringBuilder rowData = new StringBuilder();
                    for (Cell cell : row) {
                        switch (cell.getCellType()) {
                            case STRING:
                                rowData.append(cell.getStringCellValue()).append(" ");
                                break;
                            case NUMERIC:
                                rowData.append(cell.getNumericCellValue()).append(" ");
                                break;
                            case BOOLEAN:
                                rowData.append(cell.getBooleanCellValue()).append(" ");
                                break;
                            default:
                                rowData.append("UNKNOWN ").append(" ");
                        }
                    }
                    System.out.println(rowData.toString().trim());
                }

                model.addAttribute("message", "Excel file uploaded and processed successfully!");
                model.addAttribute("name", timeStampedName);

            } catch (IOException e) {
                e.printStackTrace();
                model.addAttribute("error", "Error processing Excel file.");
                return "excelUpload";
            }

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Failed to store the Excel file locally.");
            return "excelUpload";
        }

        return "excelUpload";
    }
}
