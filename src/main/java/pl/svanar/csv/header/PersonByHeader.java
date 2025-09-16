package pl.svanar.csv.header;

import com.opencsv.bean.CsvBindByPosition;
import com.opencsv.bean.CsvCustomBindByPosition;
import pl.svanar.csv.converter.CustomDateConverter;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import java.time.LocalDate;

public class PersonByHeader {
    @CsvBindByName(column = "Name")
    private String firstName;
    @CsvBindByName(column = "OtherName")
    private String otherName;
    @CsvCustomBindByName(column = "Date", converter = CustomDateConverter.class)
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
