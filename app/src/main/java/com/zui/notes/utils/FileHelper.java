package com.zui.notes.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FileHelper {
    public static boolean fileIsExist(String str) {
        if (str == null || str.length() < 1) {
            Logger.e("param invalid, filePath: " + str);
            return false;
        }
        return new File(str).exists();
    }

    public static InputStream readFile(String str) {
        if (str == null) {
            Logger.e("Invalid param. filePath is null");
            return null;
        }
        try {
            if (fileIsExist(str)) {
                return new FileInputStream(new File(str));
            }
            return null;
        } catch (Exception e) {
            Logger.e("Exception, ex: " + e.toString());
            return null;
        }
    }

    public static boolean createDirectory(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (file.exists()) {
            return true;
        }
        return file.mkdirs();
    }

    public static boolean deleteDirectory(String str) {
        File[] fileArrListFiles;
        if (str == null) {
            Logger.e("deleteDirectory :: invalid param. filePath is null");
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            Logger.e("deleteDirectory :: file is not exists. path = " + str);
            return false;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteDirectory(file2.getAbsolutePath());
                } else {
                    Logger.d("delete:" + file2.delete());
                }
            }
        }
        return file.delete();
    }

    public static boolean deleteExtraFile(String str, ArrayList<String> arrayList) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            if (!arrayList.contains(file2.getName())) {
                if (file2.isDirectory()) {
                    deleteDirectory(file2.getAbsolutePath());
                } else {
                    Logger.d("delete:" + file2.delete());
                }
            }
        }
        return true;
    }

    public static boolean copyFile(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        Logger.d("copyFile oldPath " + str + ", newPath " + str2);
        FileInputStream fileInputStream = null;
        try {
            File file = new File(str2);
            if (file.exists()) {
                Logger.d("copyFile :: file has exist!");
                IOUtils.closeQuietly(null, null);
                return true;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                IOUtils.closeQuietly(null, null);
                return false;
            }
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i == -1) {
                            fileOutputStream2.flush();
                            IOUtils.closeQuietly(fileInputStream2, fileOutputStream2);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (Exception e) {
                    fileOutputStream = fileOutputStream2;
                    e = e;
                    fileInputStream = fileInputStream2;
                    try {
                        Logger.d("e.toString :: " + e.toString());
                        IOUtils.closeQuietly(fileInputStream, fileOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.closeQuietly(fileInputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    fileOutputStream = fileOutputStream2;
                    th = th2;
                    fileInputStream = fileInputStream2;
                    IOUtils.closeQuietly(fileInputStream, fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = fileInputStream2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = fileInputStream2;
                fileOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static void copyFolder(String str, String str2) throws Throwable {
        File file;
        Logger.d("copyFolder oldDir " + str + ", toDir " + str2);
        try {
            new File(str2).mkdirs();
            String[] list = new File(str).list();
            if (list != null && list.length != 0) {
                for (String str3 : list) {
                    if (str.endsWith(File.separator)) {
                        file = new File(str + str3);
                    } else {
                        file = new File(str + File.separator + str3);
                    }
                    if (file.isDirectory()) {
                        copyFolder(file.getAbsolutePath(), str2 + File.separator + str3);
                    } else if (file.isFile()) {
                        copyFile(file.getAbsolutePath(), str2 + File.separator + str3);
                    }
                }
                return;
            }
            Logger.d("copyFolder files is null");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<File> listFilesInDir(String str) {
        return listFilesInDir(getFileByPath(str));
    }

    public static File getFileByPath(String str) {
        if (isSpace(str)) {
            return null;
        }
        return new File(str);
    }

    public static boolean isDir(File file) {
        return isFileExists(file) && file.isDirectory();
    }

    public static boolean isFileExists(File file) {
        return file != null && file.exists();
    }

    public static List<File> listFilesInDir(File file) {
        List<File> listListFilesInDir;
        if (!isDir(file)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2);
                if (file2.isDirectory() && (listListFilesInDir = listFilesInDir(file2)) != null) {
                    arrayList.addAll(listListFilesInDir);
                }
            }
        }
        return arrayList;
    }

    public static List<File> listDirsInDir(String str) {
        File fileByPath = getFileByPath(str);
        if (!isDir(fileByPath) || fileByPath == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = fileByPath.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file);
                }
            }
        }
        return arrayList;
    }

    private static boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean copyOrMoveDir(String str, String str2, boolean z) {
        return copyOrMoveDir(getFileByPath(str), getFileByPath(str2), z);
    }

    private static boolean copyOrMoveDir(File file, File file2, boolean z) {
        if (file != null && file2 != null) {
            String str = file.getPath() + File.separator;
            String str2 = file2.getPath() + File.separator;
            if (str2.contains(str)) {
                Logger.d("copyOrMoveDir :: destPath contains srsPath");
                return false;
            }
            if (!file.exists() || !file.isDirectory()) {
                Logger.d("copyOrMoveDir :: srcDir not exists or srcDir not directory");
            } else {
                if (!createOrExistsDir(file2)) {
                    Logger.d("copyOrMoveDir :: desDir not exists");
                    return false;
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    Logger.e("files is null");
                    return false;
                }
                for (File file3 : fileArrListFiles) {
                    File file4 = new File(str2 + file3.getName());
                    if (file3.isFile()) {
                        if (!copyOrMoveFile(file3, file4, z)) {
                            Logger.d("copyOrMoveDir :: copyOrMoveFile failed");
                            return false;
                        }
                    } else if (file3.isDirectory() && !copyOrMoveDir(file3, file4, z)) {
                        Logger.d("copyOrMoveDir :: copyOrMoveDir failed");
                        return false;
                    }
                }
                return !z || deleteDir(file);
            }
        }
        return false;
    }

    public static boolean createOrExistsDir(File file) {
        return file != null && (!file.exists() ? !file.mkdirs() : !file.isDirectory());
    }

    private static boolean copyOrMoveFile(File file, File file2, boolean z) {
        if (file != null && file2 != null && file.exists() && file.isFile()) {
            if ((file2.exists() && file2.isFile()) || !createOrExistsDir(file2.getParentFile())) {
                return false;
            }
            try {
                if (writeFileFromIS(file2, new FileInputStream(file), false)) {
                    return !z || deleteFile(file);
                }
                return false;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, boolean z) {
        if (file == null || inputStream == null || !createOrExistsFile(file)) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file, z));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr, 0, 1024);
                        if (i != -1) {
                            bufferedOutputStream2.write(bArr, 0, i);
                        } else {
                            bufferedOutputStream2.flush();
                            closeIO(inputStream, bufferedOutputStream2);
                            return true;
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    bufferedOutputStream = bufferedOutputStream2;
                    e.printStackTrace();
                    closeIO(inputStream, bufferedOutputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = bufferedOutputStream2;
                    closeIO(inputStream, bufferedOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public static boolean createOrExistsFile(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void closeIO(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static boolean deleteFile(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    public static boolean deleteDir(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    if (!deleteFile(file2)) {
                        return false;
                    }
                } else if (file2.isDirectory() && !deleteDir(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean deleteFile(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            return context.getContentResolver().delete(uri, null, null) == 1;
        }
        String path = FilePath.getPath(context, uri);
        if (path != null) {
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                return file.delete();
            }
        }
        return false;
    }
}
