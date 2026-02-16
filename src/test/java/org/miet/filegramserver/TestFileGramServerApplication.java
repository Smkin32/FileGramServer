package org.miet.filegramserver;

import org.springframework.boot.SpringApplication;

public class TestFileGramServerApplication {

    public static void main(String[] args) {
        SpringApplication.from(FileGramServerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
