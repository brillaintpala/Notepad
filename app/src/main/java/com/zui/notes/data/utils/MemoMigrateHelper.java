package com.zui.notes.data.utils;

import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class MemoMigrateHelper {
    public static final int DEFAULT_AUTO_SAVE_FALSE = 0;
    public static final int DEFAULT_MARK_COLOR = 5;
    public static final int DEFAULT_MARK_SIZE = 2;
    public static final int DEFAULT_PEN_COLOR = 0;
    public static final int DEFAULT_PEN_SIZE = 2;
    public static final int DEFAULT_RUBBER_SIZE = 1;
    public static final Migration MIGRATION_1_2;
    public static final Migration MIGRATION_2_1;
    public static final Migration MIGRATION_2_3;
    public static final Migration MIGRATION_3_2;
    public static final Migration MIGRATION_3_4;
    public static final Migration MIGRATION_4_3;
    public static final Migration MIGRATION_4_5;
    public static final Migration MIGRATION_5_4;
    public static final Migration MIGRATION_5_6;
    public static final Migration MIGRATION_6_5;
    public static final Migration MIGRATION_6_7;
    public static final Migration MIGRATION_7_6;
    public static final Migration MIGRATION_7_8;
    public static final Migration MIGRATION_8_7;

    static {
        int i = 1;
        int i2 = 2;
        MIGRATION_1_2 = new Migration(i, i2) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL("alter table note ADD COLUMN show_rect TEXT");
                } catch (Exception e) {
                    Logger.e("MIGRATION_1_2 has an error!!! " + e);
                }
            }
        };
        MIGRATION_2_1 = new Migration(i2, i) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.2
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL(" CREATE TABLE IF NOT EXISTS `noteTemp` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL) ");
                    database.execSQL(" INSERT INTO noteTemp (note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,create_time,update_time,screen_ori,has_hover) SELECT note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,create_time,update_time,screen_ori,has_hover FROM note ");
                    database.execSQL(" DROP TABLE note ");
                    database.execSQL(" ALTER  TABLE noteTemp  RENAME to note ");
                } catch (Exception e) {
                    Logger.e("MIGRATION_2_1 has an error!!! " + e);
                }
            }
        };
        int i3 = 3;
        MIGRATION_2_3 = new Migration(i2, i3) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.3
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL("alter table note ADD COLUMN prcogniton_graffiti TEXT");
                } catch (Exception e) {
                    Logger.e("MIGRATION_2_3 has an error!!! " + e);
                }
            }
        };
        MIGRATION_3_2 = new Migration(i3, i2) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.4
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL(" CREATE TABLE IF NOT EXISTS `noteTemp` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `show_rect` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL) ");
                    database.execSQL(" INSERT INTO noteTemp (note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover) SELECT note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover FROM note ");
                    database.execSQL(" DROP TABLE note ");
                    database.execSQL(" ALTER  TABLE noteTemp  RENAME to note ");
                } catch (Exception e) {
                    Logger.e("MIGRATION_3_2 has an error!!! " + e);
                }
            }
        };
        int i4 = 4;
        MIGRATION_3_4 = new Migration(i3, i4) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.5
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL("alter table note ADD COLUMN is_darkmode INTEGER NOT NULL DEFAULT 0");
                } catch (Exception e) {
                    Logger.e("MIGRATION_3_4 has an error!!! " + e);
                }
            }
        };
        MIGRATION_4_3 = new Migration(i4, i3) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.6
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL(" CREATE TABLE IF NOT EXISTS `noteTemp` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `show_rect` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL, `prcogniton_graffiti` TEXT) ");
                    database.execSQL(" INSERT INTO noteTemp (note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti) SELECT note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti FROM note ");
                    database.execSQL(" DROP TABLE note ");
                    database.execSQL(" ALTER  TABLE noteTemp  RENAME to note ");
                } catch (Exception e) {
                    Logger.e("MIGRATION_4_3 has an error!!! " + e);
                }
            }
        };
        int i5 = 5;
        MIGRATION_4_5 = new Migration(i4, i5) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.7
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL("alter table note ADD COLUMN note_hovertext TEXT");
                } catch (Exception e) {
                    Logger.e("MIGRATION_3_4 has an error!!! " + e);
                }
            }
        };
        MIGRATION_5_4 = new Migration(i5, i4) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.8
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL(" CREATE TABLE IF NOT EXISTS `noteTemp` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `show_rect` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL, `prcogniton_graffiti` TEXT, `is_darkmode` INTEGER NOT NULL) ");
                    database.execSQL(" INSERT INTO noteTemp (note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode) SELECT note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode  FROM note ");
                    database.execSQL(" DROP TABLE note ");
                    database.execSQL(" ALTER  TABLE noteTemp  RENAME to note ");
                } catch (Exception e) {
                    Logger.e("MIGRATION_5_4 has an error!!! " + e);
                }
            }
        };
        int i6 = 6;
        MIGRATION_5_6 = new Migration(i5, i6) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.9
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL("alter table note ADD COLUMN note_pentype INTEGER NOT NULL DEFAULT 1");
                    database.execSQL("alter table note ADD COLUMN note_pensize INTEGER NOT NULL DEFAULT 2");
                    database.execSQL("alter table note ADD COLUMN note_pencolor INTEGER NOT NULL DEFAULT 0");
                    database.execSQL("alter table note ADD COLUMN note_marksize INTEGER NOT NULL DEFAULT 2");
                    database.execSQL("alter table note ADD COLUMN note_markcolor INTEGER NOT NULL DEFAULT 5");
                    database.execSQL("alter table note ADD COLUMN note_rubbertype INTEGER NOT NULL DEFAULT 263");
                    database.execSQL("alter table note ADD COLUMN note_rubbersize INTEGER NOT NULL DEFAULT 1");
                } catch (Exception e) {
                    Logger.e("MIGRATION_5_6 has an error!!! " + e);
                }
            }
        };
        MIGRATION_6_5 = new Migration(i6, i5) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.10
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL(" CREATE TABLE IF NOT EXISTS `noteTemp` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `show_rect` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL, `prcogniton_graffiti` TEXT, `is_darkmode` INTEGER NOT NULL, `note_hovertext` TEXT) ");
                    database.execSQL(" INSERT INTO noteTemp (note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode,note_hovertext) SELECT note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode,note_hovertext  FROM note ");
                    database.execSQL(" DROP TABLE note ");
                    database.execSQL(" ALTER  TABLE noteTemp  RENAME to note ");
                } catch (Exception e) {
                    Logger.e("MIGRATION_6_5 has an error!!! " + e);
                }
            }
        };
        int i7 = 7;
        MIGRATION_6_7 = new Migration(i6, i7) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.11
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL("alter table note ADD COLUMN auto_save INTEGER NOT NULL DEFAULT 0");
                } catch (Exception e) {
                    Logger.e("MIGRATION_6_7 has an error!!! " + e);
                }
            }
        };
        MIGRATION_7_6 = new Migration(i7, i6) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.12
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL(" CREATE TABLE IF NOT EXISTS `noteTemp` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `show_rect` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL, `prcogniton_graffiti` TEXT, `is_darkmode` INTEGER NOT NULL, `note_hovertext` TEXT, `note_pentype` INTEGER NOT NULL, `note_pensize` INTEGER NOT NULL, `note_pencolor` INTEGER NOT NULL, `note_marksize` INTEGER NOT NULL, `note_markcolor` INTEGER NOT NULL, `note_rubbertype` INTEGER NOT NULL, `note_rubbersize` INTEGER NOT NULL) ");
                    database.execSQL(" INSERT INTO noteTemp (note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode,note_hovertext,note_pentype,note_pensize,note_pencolor,note_marksize,note_markcolor,note_rubbertype,note_rubbersize) SELECT note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode,note_hovertext,note_pentype,note_pensize,note_pencolor,note_marksize,note_markcolor,note_rubbertype,note_rubbersize  FROM note ");
                    database.execSQL(" DROP TABLE note ");
                    database.execSQL(" ALTER  TABLE noteTemp  RENAME to note ");
                } catch (Exception e) {
                    Logger.e("MIGRATION_7_6 has an error!!! " + e);
                }
            }
        };
        int i8 = 8;
        MIGRATION_7_8 = new Migration(i7, i8) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.13
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL("alter table note ADD COLUMN all_text TEXT");
                } catch (Exception e) {
                    Logger.e("MIGRATION_7_8 has an error!!! " + e);
                }
            }
        };
        MIGRATION_8_7 = new Migration(i8, i7) { // from class: com.zui.notes.data.utils.MemoMigrateHelper.14
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                try {
                    database.execSQL(" CREATE TABLE IF NOT EXISTS `noteTemp` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `show_rect` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL, `prcogniton_graffiti` TEXT, `is_darkmode` INTEGER NOT NULL, `note_hovertext` TEXT, `note_pentype` INTEGER NOT NULL, `note_pensize` INTEGER NOT NULL, `note_pencolor` INTEGER NOT NULL, `note_marksize` INTEGER NOT NULL, `note_markcolor` INTEGER NOT NULL, `note_rubbertype` INTEGER NOT NULL, `note_rubbersize` INTEGER NOT NULL, `auto_save` INTEGER NOT NULL) ");
                    database.execSQL(" INSERT INTO noteTemp (note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode,note_hovertext,note_pentype,note_pensize,note_pencolor,note_marksize,note_markcolor,note_rubbertype,note_rubbersize,auto_save) SELECT note_id,note_title,note_text,thumb_path,is_pinned,pen_write,ent_path,is_deleted,is_synced,image_path,show_rect,create_time,update_time,screen_ori,has_hover,prcogniton_graffiti,is_darkmode,note_hovertext,note_pentype,note_pensize,note_pencolor,note_marksize,note_markcolor,note_rubbertype,note_rubbersize,auto_save  FROM note ");
                    database.execSQL(" DROP TABLE note ");
                    database.execSQL(" ALTER  TABLE noteTemp  RENAME to note ");
                } catch (Exception e) {
                    Logger.e("MIGRATION_8_7 has an error!!! " + e);
                }
            }
        };
    }
}
