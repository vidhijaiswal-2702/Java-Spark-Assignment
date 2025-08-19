//4. Load a CSV file using Java Spark and print the schema.
package com.vidhi.spark.beginner;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

public class CsvSchema {
    public static void main(String[] args){
        SparkSession spark = SparkSession.builder()
                .appName("SchemaApp")
                .master("local[*]")
                .getOrCreate();

        Dataset<Row> df = spark.read()
                .option("header","true")
                .option("inferSchema","true")
                .csv("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\data.csv");

        df.printSchema();
        df.show();
        df.select("name").show();
        df.filter("score>90").show();
        df.groupBy("city").count().show();

        spark.close();
    }
}
