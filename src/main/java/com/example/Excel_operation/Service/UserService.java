package com.example.Excel_operation.Service;

import com.example.Excel_operation.Entity.UserEntity;
import com.example.Excel_operation.Repository.UserRepository;
import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    @Autowired
    public UserRepository userRepository;

    public void saveDetails(MultipartFile file)
    {
        DataFormatter formatter = new DataFormatter();
        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            List<UserEntity> userList = new ArrayList<>();

            for (Row row : sheet) {

                if (row.getRowNum() == 0) continue;

          UserEntity user=new UserEntity();

                user.setName(getCellValueAsString(row.getCell(2), formatter));
                user.setEmail(getCellValueAsString(row.getCell(3), formatter));


                userList.add(user);

              //  if (userList.size() >= 500) {
               //     userRepository.saveAll(userList);
             //       userList.clear();
              //  }
            }

            if (!userList.isEmpty()) {
                userRepository.saveAll(userList);
            }

        } catch (IOException e) {
            throw new RuntimeException("Fail to parse Excel file: " + e.getMessage());
        }
    }
    public List<UserEntity> getUsers()
    {
        return userRepository.findAll();
    }
    private String getCellValueAsString(Cell cell, DataFormatter formatter) {
        if (cell == null || cell.getCellType() == CellType.BLANK) {
            return "";
        }

        return formatter.formatCellValue(cell);
    }


    }

