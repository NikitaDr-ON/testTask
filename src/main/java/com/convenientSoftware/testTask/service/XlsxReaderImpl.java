package com.convenientSoftware.testTask.service;

import com.convenientSoftware.testTask.dto.XlsxDto;
import lombok.extern.slf4j.Slf4j;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;
import org.dhatim.fastexcel.reader.Sheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.stream.Stream;

@Service
@Slf4j
public class XlsxReaderImpl implements XlsxReader {

    private final QuickSelect quickSelect;

    @Autowired
    public XlsxReaderImpl(QuickSelect quickSelect) {
        this.quickSelect = quickSelect;
    }

    @Override
    public double findNMinimalNumber(XlsxDto excel) {
        String path = excel.getPath();
        int nMinimalNumberToFind = excel.getNMinimalNumber();
        try (FileInputStream file = new FileInputStream(path);
             ReadableWorkbook workbook = new ReadableWorkbook(file)) {

            Double[] numbersFromExcel = readFileToArray(workbook);
            return quickSelect.findNElement(numbersFromExcel, 0,
                    numbersFromExcel.length - 1, nMinimalNumberToFind);

        } catch (FileNotFoundException e) {
            log.error("Файл не найден: {}", path, e);
            throw new RuntimeException("Файл не найден: " + path);
        } catch (IOException e) {
            log.error("Ошибка чтения файла: {}", path, e);
            throw new RuntimeException("Ошибка чтения файла: " + path);
        }
    }


    private Double[] readFileToArray(ReadableWorkbook workbook) {
        log.info("Запись ячеек из файла в массив");
        ArrayList<Double> data = new ArrayList<>();
        Sheet sheet = workbook.getFirstSheet();
        try (Stream<Row> rows = sheet.openStream()) {
            Iterator<Row> rowsIterator = rows.iterator();
            while (rowsIterator.hasNext()) {
                Row row = rowsIterator.next();
                if (row.getCellAsNumber(0).isPresent()) {
                    data.add(row.getCellAsNumber(0).get().doubleValue());
                }

            }
        } catch (IOException e) {
            log.info("Ошибка чтения данных из листа", e);
            throw new RuntimeException("Ошибка чтения данных из листа");
        }
        return data.toArray(new Double[0]);
    }

}
