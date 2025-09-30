package com.phcorra.gym_tracker_mcpv2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection="user")
public class UserModel {

    @Id
    private String id;

    private String name;

    private int age;

    private Float weight;

    private Float height;

    private List<MealReportModel> mealReports = new ArrayList<>();

    private List<TrainingSetModel> trainingSets = new ArrayList<>();

}
