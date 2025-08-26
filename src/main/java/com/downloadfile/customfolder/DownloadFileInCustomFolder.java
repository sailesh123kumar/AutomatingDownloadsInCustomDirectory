package com.downloadfile.customfolder;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DownloadFileInCustomFolder {

	public static void main(String[] args) throws InterruptedException {

		String downloadFilePath = System.getProperty("user.dir") + File.separator + "jenkinsDownload";
		System.out.println(downloadFilePath);
		File jenkinsFiledownload = new File(downloadFilePath);

		if (!jenkinsFiledownload.exists()) {
			System.out.println("JenkinsdDownload folder does not exist!!!");
			if (jenkinsFiledownload.mkdir()) {
				System.out.println("JenkinsDownload folder created!!!");
			}
		}

		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");

		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.default_directory", downloadFilePath);
		prefs.put("download.prompt_for_download", false);
		chromeOptions.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(chromeOptions);
		driver.get("https://get.jenkins.io/war-stable/2.516.2/jenkins.war");

		File jenkinsFile = new File(jenkinsFiledownload, "jenkins.war");

		int timeOutInSeconds = 30;
		int elapsedtime = 0;
		while (elapsedtime < timeOutInSeconds && !jenkinsFile.exists()) {
			Thread.sleep(1000);
			elapsedtime++;
			System.out.println("waiting for download to complete...!!!");
		}

		if (jenkinsFile.exists()) {
			System.out.println("Jenkins file downloaded successfully");
		}

		driver.quit();
		
		if(deleteDirectory(jenkinsFiledownload)) {
	        System.out.println("✅ Folder and all contents deleted successfully!");
	    } else {
	        System.out.println("❌ Failed to delete folder.");
	    }

	}

// Recursive function to delete folder contents
	public static boolean deleteDirectory(File dir) {
		if (dir.isDirectory()) {
			File[] files = dir.listFiles();
			if (files != null) {
				for (File file : files) {
					deleteDirectory(file); // Recursively delete sub-files/folders
				}
			}
		}
		return dir.delete(); // Delete the file or empty folder
	}
}
