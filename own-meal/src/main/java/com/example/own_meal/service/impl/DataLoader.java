//package com.example.own_meal.service.impl;
//
//import com.example.own_meal.model.Food;
//import com.example.own_meal.repository.FoodRepository;
//import com.fasterxml.jackson.databind.DeserializationFeature;
//import com.fasterxml.jackson.databind.MappingIterator;
//import com.fasterxml.jackson.databind.PropertyNamingStrategies;
//import com.fasterxml.jackson.dataformat.csv.CsvMapper;
//import com.fasterxml.jackson.dataformat.csv.CsvSchema;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.io.FileNotFoundException;
//import java.io.Reader;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.util.List;
//
//@Component
//public class DataLoader implements CommandLineRunner {
//    private final FoodRepository foodRepository;
//    private final String foodsCsvPath;
//    private final CsvMapper csvMapper;
//
//    @Autowired
//    public DataLoader(FoodRepository foodRepository,
//                      @Value("${app.foods.path}") String foodsCsvPath) {
//        this.foodRepository = foodRepository;
//        this.foodsCsvPath   = foodsCsvPath.trim();
//
//        // Tạo riêng một instance CsvMapper
//        CsvMapper mapper = new CsvMapper();
//        // Cấu hình naming strategy
//        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
//        // Không fail on unknown properties
//        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//
//        this.csvMapper = mapper;
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        // trim để tránh space thừa
//        Path path = Paths.get(foodsCsvPath.trim());
//
//        if (!Files.exists(path) || !Files.isReadable(path)) {
//            throw new FileNotFoundException("Không tìm thấy hoặc không đọc được file CSV: " + foodsCsvPath);
//        }
//
//        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
//            CsvSchema schema = CsvSchema.emptySchema()
//                    .withHeader()               // hàng đầu là header
//                    .withColumnSeparator(',');  // nếu CSV dùng dấu chấm phẩy
//
//            MappingIterator<Food> it = csvMapper
//                    .readerFor(Food.class)
//                    .with(schema)
//                    .readValues(reader);
//
//            List<Food> foods = it.readAll();
//            foodRepository.saveAll(foods);
//            System.out.printf("✅ Imported %d foods from %s%n", foods.size(), foodsCsvPath);
//        }
//    }
//
//}
