package pl.svanar.csv.position;

import com.opencsv.bean.CsvBindByPosition;
import com.opencsv.bean.CsvCustomBindByPosition;
import pl.svanar.csv.converter.CustomDateConverter;

import java.time.LocalDate;

public class PersonByPosition {
    @CsvBindByPosition(position = 0)
    private String firstName;
    @CsvBindByPosition(position = 1)
    private String otherName;
    @CsvCustomBindByPosition(position = 2, converter = CustomDateConverter.class)
    private LocalDate date;

    @Override
    public String toString() {
        return "PersonByPosition{" +
                "firstName='" + firstName + '\'' +
                ", otherName='" + otherName + '\'' +
                ", date=" + date +
                '}';
    }
}
