package com.FileManager;

import com.FileManager.gui.FileManagerGUI;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // ============ 核心修复：直接写死你真实的SQL文件绝对路径  ============
        String sqlFilePath = "D:\\二班第六组课设\\file_manager_db.sql";

        // 初始化数据库（不会再报找不到文件）
        DBUtil.initDatabaseFromSqlFile(sqlFilePath);

        // 启动文件管理器GUI界面
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            FileManagerGUI frame = new FileManagerGUI();
            frame.setVisible(true);
        });
    }
}