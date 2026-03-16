/*
 * Copyright 2007-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Properties;

public class MavenWrapperDownloader {

    private static final String WRAPPER_VERSION = "3.2.0";

    private static final String DEFAULT_WRAPPER_URL = "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/"
            + WRAPPER_VERSION + "/maven-wrapper-" + WRAPPER_VERSION + ".jar";

    private static final String MAVEN_WRAPPER_PROPERTIES_PATH = ".mvn/wrapper/maven-wrapper.properties";

    private static final String MAVEN_WRAPPER_JAR_PATH = ".mvn/wrapper/maven-wrapper.jar";

    private static final String PROPERTY_NAME_WRAPPER_URL = "wrapperUrl";

    public static void main(String[] args) {
        System.out.println("- Downloader do Maven Wrapper");
        File baseDirectory = new File(args.length > 0 ? args[0] : System.getProperty("user.dir"));
        System.out.println("- Diretório base: " + baseDirectory.getAbsolutePath());

        File mavenWrapperPropertyFile = new File(baseDirectory, MAVEN_WRAPPER_PROPERTIES_PATH);
        String url = DEFAULT_WRAPPER_URL;

        if (mavenWrapperPropertyFile.exists()) {
            Properties mavenWrapperProperties = new Properties();
            try (FileInputStream inputStream = new FileInputStream(mavenWrapperPropertyFile)) {
                mavenWrapperProperties.load(inputStream);
                url = mavenWrapperProperties.getProperty(PROPERTY_NAME_WRAPPER_URL, url);
            } catch (IOException e) {
                System.out.println("- Não foi possível ler " + mavenWrapperPropertyFile.getAbsolutePath());
            }
        }

        System.out.println("- Baixando: " + url);

        File outputFile = new File(baseDirectory, MAVEN_WRAPPER_JAR_PATH);
        if (!outputFile.getParentFile().exists() && !outputFile.getParentFile().mkdirs()) {
            System.out.println("- Falha ao criar diretório: " + outputFile.getParentFile().getAbsolutePath());
            System.exit(1);
        }

        try {
            downloadFileFromURL(url, outputFile);
            System.out.println("- Salvo em: " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("- Erro ao baixar o Maven Wrapper: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void downloadFileFromURL(String urlString, File destination) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(15000);
        connection.setInstanceFollowRedirects(true);

        int responseCode = connection.getResponseCode();
        if (responseCode >= 400) {
            throw new IOException("HTTP " + responseCode + " ao baixar " + urlString);
        }

        try (ReadableByteChannel readableByteChannel = Channels.newChannel(connection.getInputStream());
             FileOutputStream fileOutputStream = new FileOutputStream(destination)) {
            fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
        } finally {
            connection.disconnect();
        }
    }
}
