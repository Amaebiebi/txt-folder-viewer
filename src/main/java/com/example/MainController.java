package com.example;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.File;
import javafx.stage.Stage;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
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
            selectDirPath = selectDir.getPath();
            System.out.println("パス："+ selectDirPath);
            dirList = folderList.getItems();
            dirList.add(selectDirPath);
        });

        folderList.setOnMouseClicked((MouseEvent)->{
            String str = folderList.getSelectionModel().getSelectedItem();
            System.out.println(str);
        });
        


    }
}
