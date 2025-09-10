package com.es.surfbi.util;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class DownloadZipUtil {
	private static final int BUFFER_SIZE = 4096;
	public void deleteDir(File file) {
		File[] contents = file.listFiles();
		if (contents != null) {
			for (File f : contents) {
				deleteDir(f);
			}
		}
		file.delete();
	}
	/**
	 * Extracts a zip entry (file entry)
	 * @param zipIn
	 * @param filePath
	 * @throws IOException
	 */
	private void extractFile(ZipInputStream zipIn, String filePath) throws IOException {

		BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePath));
		byte[] bytesIn = new byte[BUFFER_SIZE];
		int read = 0;
		while ((read = zipIn.read(bytesIn)) != -1) {
			bos.write(bytesIn, 0, read);
		}
		bos.close();

	}
	/**
	 * Extracts a zip file specified by the zipFilePath to a directory specified by
	 * destDirectory (will be created if does not exists)
	 * @param zipIn
	 * @param destDirectory
	 * @throws IOException
	 */
	public ArrayList<String> unzip(ZipInputStream zipIn, String destDirectory) throws IOException {
		ArrayList<String> imageNamesArray = new ArrayList<String>();
		File destDir = new File(destDirectory);
		if (!destDir.exists()) {
			destDir.mkdir();
		}
		//  ZipInputStream zipIn = new ZipInputStream(new FileInputStream(zipFilePath));
		ZipEntry entry = zipIn.getNextEntry();
        if(entry == null)
        	throw new IOException("ZIP FILE IS EMPTY. PLEASE UPLOAD NEW ZIP FILE");
		// iterates over entries in the zip file
		while (entry != null) {
			String fileName = entry.getName();
			if(fileName.endsWith(".jpg") || fileName.endsWith(".png") || fileName.endsWith(".gif"))
				imageNamesArray.add(fileName.split("/")[fileName.split("/").length-1]);


			if (!entry.isDirectory()) {
				String filePath = destDirectory + File.separator + entry.getName().split("/")[fileName.split("/").length-1];
				// if the entry is a file, extracts it
				extractFile(zipIn, filePath);
			} else {
				// if the entry is a directory, make the directory
				//	File dir = new File(filePath);
				//dir.mkdir();
			}
			zipIn.closeEntry();
			entry = zipIn.getNextEntry();
		}
		zipIn.close();
		return imageNamesArray;
	}

}
