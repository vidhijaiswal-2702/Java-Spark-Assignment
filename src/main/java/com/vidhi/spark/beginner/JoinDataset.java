// 6. Write a Java Spark program to join two datasets based on a common key
package com.vidhi.spark.beginner;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

public class JoinDataset {
    public static void main(String[] args) {
        SparkSession spark = SparkSession.builder()
                .appName("SchemaApp")
                .master("local[*]")
                .getOrCreate();

        Dataset<Row> empDf = spark.read().json("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\employees.json");

        Dataset<Row> deptDf = spark.read().json("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\dept.json");

        // Register as temporary SQL tables
        empDf.createOrReplaceTempView("employees");
        deptDf.createOrReplaceTempView("departments");

        // Run Spark SQL join
        Dataset<Row> result = spark.sql(
                "SELECT e.emp_id, e.name,d.dept_name " +
                        "from employees e " +
                        "JOIN departments d on e.dept_id = d.dept_id"

        );

        Dataset<Row> leftResult = spark.sql(
                "SELECT * FROM employees e " +
                        "LEFT JOIN departments d on e.dept_id = d.dept_id  "
        );

        result.show();

        leftResult.show();

        spark.close();
    }
    }
