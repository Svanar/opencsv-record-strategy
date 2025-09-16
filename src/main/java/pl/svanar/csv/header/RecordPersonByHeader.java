package pl.svanar.csv.header;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import pl.svanar.csv.converter.CustomDateConverter;

import java.time.LocalDate;

public record RecordPersonByHeader(
        @CsvBindByName(column = "Name")
        String firstName,
        @CsvBindByName(column = "OtherName")
        String otherName,
        @CsvCustomBindByName(column = "Date", converter = CustomDateConverter.class)
        LocalDate date
) {

}
