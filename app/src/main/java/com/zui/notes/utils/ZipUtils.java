package com.zui.notes.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class ZipUtils {
    private ZipUtils() {
    }

    public static void zipFolder(String str, String str2) throws Exception {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
        File file = new File(str);
        zipFiles(file.getParent() + File.separator, file.getName(), zipOutputStream);
        zipOutputStream.finish();
        zipOutputStream.close();
    }

    private static void zipFiles(String str, String str2, ZipOutputStream zipOutputStream) throws Exception {
        if (zipOutputStream == null) {
            return;
        }
        File file = new File(str + str2);
        if (file.isFile()) {
            ZipEntry zipEntry = new ZipEntry(str2);
            FileInputStream fileInputStream = new FileInputStream(file);
            zipOutputStream.putNextEntry(zipEntry);
            byte[] bArr = new byte[8192];
            while (true) {
                try {
                    try {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            zipOutputStream.write(bArr, 0, i);
                        }
                    } catch (Exception e) {
                        Logger.e("buffer copy failed!" + e.getMessage());
                    }
                } catch (Throwable th) {
                    fileInputStream.close();
                    zipOutputStream.closeEntry();
                    throw th;
                }
            }
            fileInputStream.close();
            zipOutputStream.closeEntry();
            return;
        }
        String[] list = file.list();
        if (list == null || list.length <= 0) {
            zipOutputStream.putNextEntry(new ZipEntry(str2 + File.separator));
            zipOutputStream.closeEntry();
            return;
        }
        for (String str3 : list) {
            zipFiles(str, str2 + File.separator + str3, zipOutputStream);
        }
    }

    private static File getRealFileName(String str, String str2) {
        String[] strArrSplit = str2.split("/");
        StringBuilder sb = new StringBuilder();
        if (str.trim().equals("") || str.trim().endsWith(File.separator)) {
            sb.append(str);
        } else {
            sb.append(str).append(File.separator);
        }
        if (strArrSplit.length > 1) {
            for (int i = 0; i < strArrSplit.length - 1; i++) {
                sb.append(strArrSplit[i]).append(File.separator);
                File file = new File(sb.toString());
                if (!file.exists()) {
                    Logger.d("mkdirs: " + file.mkdirs());
                }
            }
            return new File(sb.toString(), strArrSplit[strArrSplit.length - 1]);
        }
        return new File(str, str2);
    }

    public static void unZipFolder(String str, String str2) throws Exception {
        File parentFile;
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        while (true) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    String name = nextEntry.getName();
                    if (nextEntry.isDirectory()) {
                        new File(str2 + File.separator + name.substring(0, name.length() - 1)).mkdirs();
                    } else {
                        File file = new File(str2 + File.separator + name);
                        if (!file.exists() && (parentFile = file.getParentFile()) != null) {
                            parentFile.mkdirs();
                            file.createNewFile();
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                                fileOutputStream2.flush();
                            }
                            fileOutputStream2.close();
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            Logger.e("UnZip Floder is failed : " + e.getMessage());
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            zipInputStream.close();
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            zipInputStream.close();
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        zipInputStream.close();
    }
}
