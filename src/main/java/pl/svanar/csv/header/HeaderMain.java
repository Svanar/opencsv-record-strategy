package pl.svanar.csv.header;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.List;

class HeaderMain {
    public static void main(String[] args) {
        String csv = """
                Name,OtherName,Date
                FirstName1,LastName1,01.01.2025
                FirstName2,LastName2,12.12.2025
                """;

        parseClassPerson(csv);
        parseRecordPerson(csv);
    }

    private static void parseClassPerson(String csv) {
        try (Reader reader = new StringReader(csv)) {
            CsvToBean<PersonByHeader> parser =
                    new CsvToBeanBuilder<PersonByHeader>(reader)
                            .withType(PersonByHeader.class)
                            .build();

            List<PersonByHeader> output = parser.parse();
            System.out.println("Class parsing:");
            output.forEach(System.out::println);

        } catch (IOException exc) {
            exc.printStackTrace();
        }
    }

    private static void parseRecordPerson(String csv) {
        try (Reader reader = new StringReader(csv)) {
            RecordHeaderColumnNameMappingStrategy<RecordPersonByHeader> strategy =
                    new RecordHeaderColumnNameMappingStrategy<>();
            strategy.setType(RecordPersonByHeader.class);

            CsvToBean<RecordPersonByHeader> parser =
                    new CsvToBeanBuilder<RecordPersonByHeader>(reader)
                            .withMappingStrategy(strategy)
                            .build();

            List<RecordPersonByHeader> output = parser.parse();
            System.out.println("Record parsing:");
            output.forEach(System.out::println);

        } catch (IOException exc) {
            exc.printStackTrace();
        }
    }
}
