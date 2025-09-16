package pl.svanar.csv.position;

import com.opencsv.bean.CsvBindByPosition;
import com.opencsv.bean.CsvCustomBindByPosition;
import pl.svanar.csv.converter.CustomDateConverter;

import java.time.LocalDate;

public record RecordPersonByPosition(
        @CsvBindByPosition(position = 0)
        String firstName,
        @CsvBindByPosition(position = 1)
        String lastName,
        @CsvCustomBindByPosition(position = 2, converter = CustomDateConverter.class)
        LocalDate date
) {

}
