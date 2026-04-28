package testdata;


import models.AdditionRequest;
import models.EntityRequest;

import java.util.List;

public class TestData {

    public static final EntityRequest DEFAULT_ENTITY = EntityRequest.builder()
            .addition(AdditionRequest.builder()
                    .additionalInfo("Дополнительная информация")
                    .additionalNumber(123)
                    .build())
            .importantNumbers(List.of(42, 87, 15))
            .title("Заголовок сущности")
            .verified(true)
            .build();

    public static final EntityRequest UPDATED_ENTITY = EntityRequest.builder()
            .addition(AdditionRequest.builder()
                    .additionalInfo("Обновлённая информация")
                    .additionalNumber(999)
                    .build())
            .importantNumbers(List.of(100, 200))
            .title("Обновлённый заголовок")
            .verified(false)
            .build();


}
