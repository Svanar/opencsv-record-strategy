package pl.svanar.csv.position;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.List;

public class CsvPositionMain {

    public static void main(String[] args) {
        String csv = """
                FirstName1,LastName1,01.01.2025
                FirstName2,LastName2,12.12.2025
                """;

        parseClassPerson(csv);
        parseRecordPerson(csv);
    }

    private static void parseClassPerson(String csv) {
        try (Reader reader = new StringReader(csv)) {
            CsvToBean<PersonByPosition> parser =
                    new CsvToBeanBuilder<PersonByPosition>(reader)
                            .withType(PersonByPosition.class)
                            .build();

            List<PersonByPosition> output = parser.parse();
            System.out.println("Class parsing:");
            output.forEach(System.out::println);

        } catch (IOException exc) {
            exc.printStackTrace();
        }
    }

    private static void parseRecordPerson(String csv) {
        try (Reader reader = new StringReader(csv)) {
            RecordColumnPositionMappingStrategy<RecordPersonByPosition> strategy =
                    new RecordColumnPositionMappingStrategy<>();
            strategy.setType(RecordPersonByPosition.class);

            CsvToBean<RecordPersonByPosition> parser =
                    new CsvToBeanBuilder<RecordPersonByPosition>(reader)
                            .withMappingStrategy(strategy)
//                            .withType(RecordPersonByPosition.class)
                            .build();

            List<RecordPersonByPosition> output = parser.parse();
            System.out.println("Record parsing:");
            output.forEach(System.out::println);

        } catch (IOException exc) {
            exc.printStackTrace();
        }
    }

}
