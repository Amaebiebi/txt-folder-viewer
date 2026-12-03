package com.example;
import java.io.IOException;
import java.nio.file.*;
import java.util.stream.*;
import java.io.File;
import javafx.stage.Stage;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.MouseEvent;
import javafx.stage.DirectoryChooser;
import java.nio.charset.StandardCharsets;


public class MainController {
    @FXML
    private ListView<String> folderList;

    @FXML
    private MenuItem deleteFolderMenuItem;

    @FXML
    private Button addFolderButton;

    @FXML
    private TreeView<Path> fileTreeView;

    @FXML
    private TextArea previewArea;

    File selectDir = null;
    String selectDirPath = "";
    ObservableList<String> dirList = null;
    

    @FXML
    private void initialize() {
        // Hint: initialize() will be called when the associated FXML has been completely loaded.
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("フォルダを選択");
        
        

        
        //フォルダ追加ボタン
        addFolderButton.setOnAction((e)->{
            selectDir = chooser.showDialog(null);
            if(selectDir == null){
                return;
            }
            selectDirPath = selectDir.getPath();
            System.out.println("パス："+ selectDirPath);
            dirList = folderList.getItems();
            dirList.add(selectDirPath);
        });

        Path path = Path.of(selectDirPath);
        TreeItem<Path> root = new TreeItem<Path>(path);


        folderList.setOnMouseClicked((MouseEvent)->{
            
            String str = folderList.getSelectionModel().getSelectedItem();
            System.out.println(str);
            try(Stream<Path> stream = Files.walk(Path.of(selectDirPath))){
                stream.forEach(System.out::println);
                stream.close();
            }catch(IOException e){
                System.out.println(e);
            }
            
            // try (DirectoryStream<Path> stream = Files.newDirectoryStream(root.getValue())) {
            // for (Path child : stream) {
            //     root.getChildren().add(createLazyItem(child));
            // }
            // } catch (IOException | SecurityException e) {
            //     // 必要に応じてログ出力など
            // }
        });

        
        


    }
}
