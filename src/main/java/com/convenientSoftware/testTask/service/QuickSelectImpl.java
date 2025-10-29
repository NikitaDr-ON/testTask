package com.convenientSoftware.testTask.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class QuickSelectImpl implements QuickSelect {
    @Override
    public Double findNElement(Double[] arr, int startPosition, int endPosition, int nNumber) {
        log.info("Поиск n: {} элемента, начальная позиция: {}, конечная позиция: {}", nNumber,startPosition, endPosition);
        int currentSize = endPosition - startPosition + 1;
        if (nNumber < 1 || nNumber > currentSize) {
            return 0.0;
        }
        int pos = partition(arr, startPosition, endPosition);
        int elementsFromStart = pos - startPosition;
        if (elementsFromStart == nNumber - 1) {
            return arr[pos];
        } else if (elementsFromStart > nNumber - 1) {
            return findNElement(arr, startPosition, pos - 1, nNumber);
        } else {
            return findNElement(arr, pos + 1, endPosition, nNumber - elementsFromStart - 1);
        }
    }

    private int partition(Double[] arr, int startPosition, int endPosition) {
        log.info("разбиение массива относительно опорной точки. Стартовая позиция: {}, конечная позиция: {}",
                startPosition, endPosition);
        double pivot = arr[endPosition];
        int i = startPosition;
        for (int j = startPosition; j <= endPosition - 1; j++) {
            if (arr[j] <= pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, endPosition);
        return i;
    }

    private void swap(Double[] arr, int firstNumber, int secondNumber) {
        log.info("swap числа {} и {}", firstNumber, secondNumber);
        double temp = arr[secondNumber];
        arr[secondNumber] = arr[firstNumber];
        arr[firstNumber] = temp;
    }
}
