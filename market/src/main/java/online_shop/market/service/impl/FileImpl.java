package online_shop.market.service.impl;

import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import lombok.RequiredArgsConstructor;
import online_shop.market.handler.CustomNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class FileImpl {

    private final MinioClient minioClient;
    private String containerName = "market";

    public String uploadFile(MultipartFile file) {
        try (InputStream inputStream = file.getInputStream()) {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(containerName)
                            .object(fileName)
                            .stream(inputStream, inputStream.available(), -1)
                            .contentType(file.getContentType())
                            .build()
            );
            return fileName;

        } catch (Exception e) {
            e.printStackTrace();
            throw new CustomNotFoundException("Error uploading file: ");
        }
    }

        public InputStream downloadFile(String fileName){
            try {
                return minioClient.getObject(
                        GetObjectArgs.builder()
                                .bucket(containerName)
                                .object(fileName)
                                .build()
                );
            } catch (Exception e) {
                throw new CustomNotFoundException("Error on downloading file ");
            }
        }

        public void deleteFile(String fileName){
            try {
                minioClient.removeObject(
                        RemoveObjectArgs.builder()
                                .bucket(containerName)
                                .object(fileName)
                                .build()
                );
            } catch (Exception e) {
                throw new CustomNotFoundException("Error file not founded: ");
            }
    }
}
