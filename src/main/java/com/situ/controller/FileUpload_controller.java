package com.situ.controller;

import com.situ.dto.ResultData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
public class FileUpload_controller {
    @Value("${file.uploadFolder}")
    private String uploadFolder;

    @Value("${file.staticAccessPath}")
    private String staticAccessPath;

    @RequestMapping("file_upload")
    public ResultData upload(MultipartFile file)  {
        String basicDir = "avatar";
        String fileName = file.getOriginalFilename();

        if (!isImageFile(fileName)) {
            return new ResultData(-1, "只允许上传图片文件");
        }

        String filePath = uploadFolder + basicDir + File.separator;
        File targetFile = new File(filePath);
        if (!targetFile.exists()) {
            targetFile.mkdirs();
        }

        try {
            String newFileName = UUID.randomUUID().toString() + ".jpg";
            String fullFilePath = filePath + newFileName;

            convertToJpg(file, fullFilePath);

            String url = "/uploads/" + basicDir + "/" + newFileName;
            return new ResultData(1, url);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData(-1, "文件上传失败");
        }
    }

    private boolean isImageFile(String fileName) {
        if (fileName == null) return false;
        String ext = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        return ext.equals("jpg") || ext.equals("jpeg") || ext.equals("png") || ext.equals("gif") || ext.equals("bmp");
    }


    private void convertToJpg(MultipartFile file, String outputPath) throws IOException {

        BufferedImage originalImage = ImageIO.read(file.getInputStream());

        BufferedImage jpgImage = new BufferedImage(
            originalImage.getWidth(),
            originalImage.getHeight(),
            BufferedImage.TYPE_INT_RGB
        );

        Graphics2D g2d = jpgImage.createGraphics();
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, originalImage.getWidth(), originalImage.getHeight());
        g2d.drawImage(originalImage, 0, 0, null);
        g2d.dispose();

        File outputFile = new File(outputPath);
        ImageIO.write(jpgImage, "jpg", outputFile);
    }
}
