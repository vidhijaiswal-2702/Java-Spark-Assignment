//2. Implement a Java Spark program to filter lines containing a specific keyword.
package com.vidhi.spark.beginner;

import org.apache.spark.SparkConf;
import org.apache.spark.SparkContext;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

public class FilterKeyword {
    public static void main(String[] args){

        SparkConf conf = new SparkConf().setAppName("FilteredKeywordApp")
                .setMaster("local[*]");

        JavaSparkContext sc = new JavaSparkContext(conf);

        JavaRDD<String> lines = sc.textFile("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\input.txt");

        JavaRDD<String> filtered = lines.filter(line->line.contains("spark"));

        filtered.collect().forEach(System.out::println);




        sc.close();

    }
}
