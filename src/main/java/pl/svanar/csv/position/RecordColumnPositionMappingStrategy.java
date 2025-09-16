package pl.svanar.csv.position;

import com.opencsv.bean.BeanField;
import com.opencsv.bean.ColumnPositionMappingStrategy;
import com.opencsv.bean.processor.PreAssignmentProcessor;
import com.opencsv.bean.validators.PreAssignmentValidator;
import com.opencsv.exceptions.CsvBadConverterException;
import com.opencsv.exceptions.CsvBeanIntrospectionException;
import com.opencsv.exceptions.CsvChainedException;
import com.opencsv.exceptions.CsvFieldAssignmentException;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class RecordColumnPositionMappingStrategy<T extends Record> extends ColumnPositionMappingStrategy<T> {
    private RecordComponent[] components;
    private Constructor<? extends T> constructor;

    @Override
    public void setType(Class<? extends T> type) throws CsvBadConverterException {
        super.setType(type);

        components = type.getRecordComponents();
        Class<?>[] types = Arrays.stream(components)
                .map(RecordComponent::getType)
                .toArray(Class<?>[]::new);
        try {
            constructor = type.getConstructor(types);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public T populateNewBean(
            String[] line
    ) throws CsvBeanIntrospectionException, CsvFieldAssignmentException, CsvChainedException {
        Map<String, Object> fields = new HashMap<>();

        for (int column = 0; column < line.length; column++) {
            BeanField<T, Integer> field = findField(column);
            if (field == null) {
                continue;
            }
            String value = line[column];
            Object convertedValue = extractValue(field, value);
            fields.put(field.getField().getName(), convertedValue);

        }

        Object[] args = Arrays.stream(components)
                .map(component -> fields.get(component.getName()))
                .toArray();

        try {
            return constructor.newInstance(args);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private Object extractValue(
            BeanField<T, Integer> beanField,
            String value
    ) {
        Field field = beanField.getField();
        PreAssignmentProcessor[] processors = field.getAnnotationsByType(PreAssignmentProcessor.class);

        String fieldValue = value;

        for (PreAssignmentProcessor processor : processors) {
//            fieldValue = preProcessValue(processor, fieldValue, field);
        }

        PreAssignmentValidator[] validators = field.getAnnotationsByType(PreAssignmentValidator.class);

        for (PreAssignmentValidator validator : validators) {
//            validateValue(validator, fieldValue, field, beanField);
        }

        try {
            Method method = beanField.getClass().getDeclaredMethod("convert", String.class);
            method.setAccessible(true);
            return method.invoke(beanField, fieldValue);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

}
