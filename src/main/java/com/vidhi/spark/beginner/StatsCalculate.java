//5. Implement a Java Spark application to compute average, min, max of numeric column in CSV
package com.vidhi.spark.beginner;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;


import static org.apache.spark.sql.functions.avg;
import static org.apache.spark.sql.functions.max;
import static org.apache.spark.sql.functions.min;
public class StatsCalculate {
    public static void main(String[] args) {
        SparkSession spark = SparkSession.builder()
                .appName("SchemaApp")
                .master("local[*]")
                .getOrCreate();

        Dataset<Row> df = spark.read()
                .option("header","true")
                .option("inferSchema","true")
                .csv("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\data.csv");

        df.agg(
         avg("score").alias("Average"),
         max("score") .alias("Maximum"),
         min("score").alias("Minimum")

        ).show();

        spark.close();



    }
    }
