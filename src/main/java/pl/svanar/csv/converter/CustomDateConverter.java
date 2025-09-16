package pl.svanar.csv.converter;

import com.opencsv.bean.AbstractBeanField;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CustomDateConverter<E, V> extends AbstractBeanField<E, V> {

    @Override
    protected Object convert(String value) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return LocalDate.parse(value, formatter);
    }
}
