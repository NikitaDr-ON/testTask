package com.convenientSoftware.testTask.controller;

import com.convenientSoftware.testTask.dto.XlsxDto;
import com.convenientSoftware.testTask.service.XlsxReader;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/xlsx")
@Tag(name = "xlsx API")
public class XlsxController {

    private final XlsxReader excelReader;

    @Autowired
    public XlsxController(XlsxReader excelReader) {
        this.excelReader = excelReader;
    }

    @Operation(
            summary = "поиск N минимального числа из файла",
            description = "на вход передается путь к файлу и число N, после чего в файле" +
                    " осуществляется поиск N минимального числа"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok")})
    @PostMapping("/postPath")
    public double findNMinimalNumberInExcel(@RequestBody XlsxDto xlsxDto) {
        log.info("Отправлен post запрос на поиск n минимального числа в excel. Входные параметры: {}", xlsxDto);
        return excelReader.findNMinimalNumber(xlsxDto);
    }
}
