package com.gowtham.AIWithTools.Tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

@Component
public class WebsiteTools {
    private final Path workspace =
            Path.of("generated-site").toAbsolutePath().normalize();

    public WebsiteTools(){
        try {
            Files.createDirectories(workspace);
        } catch (IOException e){
            throw new IllegalStateException("Cannot Create workspace directory" + e.getMessage());
        }
    }

    @Tool(description = """
            Creates a new directory inside website workspace
            """)
    public String createDirectory(
            @ToolParam(description = "Relative directory path, for example brewlab")
            String path){
        try {
            Path directory = safePath(path);
            Files.createDirectory(directory);
            return "Directory created Successfully";
        } catch (IOException e){
            throw new IllegalStateException("Error Creating Directory "+ e.getMessage());
        }
    }

    @Tool(description = """
            Creates or overwrites a text in website directory.
            Use this to create HTML, CSS or Javascript files.
            """)
    public String writeFile(
            @ToolParam(description = "Relative file path, for example brewlab/index.html")
            String path,
            @ToolParam(description = "Complete content that should be written into the file")
            String content){
        try {
            Path file = safePath(path);
            Files.createDirectories(file.getParent());
            Files.writeString(file,content,StandardCharsets.UTF_8);
            return "File written Successfully "+path;
        } catch (IOException e){
            throw new IllegalStateException("Error writing to file "+e.getMessage());
        }
    }

    @Tool(description = """
            Reads the contents of an existing file from the website workspace
            """)
    public String readFile(
            @ToolParam(description = "Relative file path")
            String path){
        try{
            return Files.readString(safePath(path), StandardCharsets.UTF_8);
        } catch (IOException e){
            throw new IllegalStateException("Error Reading File "+e.getMessage());
        }
    }

    @Tool(description = """
            Lists down the all files and directories inside a website project
            """)
    public String listFiles(
            @ToolParam(description = "Relative directory path, for example brewlab")
            String path){
        try {
            Path directory = safePath(path);
            if(!Files.exists(directory)){
                throw new IllegalStateException("Directory doesn't exist");
            }
            try (var files = Files.walk(directory)){
                return files
                        .filter(file -> !file.equals(directory))
                        .map(workspace::relativize)
                        .map(Path::toString)
                        .collect(Collectors.joining("\n"));
            }
        } catch (IOException e){
            throw new IllegalStateException("Error listing files in directory "+e.getMessage());
        }
    }

    private Path safePath(String path){
        Path resolved = workspace.resolve(path).normalize();
        if(!resolved.startsWith(workspace)){
            throw new IllegalStateException("Access outside generated-sites is not allowed");
        }
        return resolved;
    }

}
