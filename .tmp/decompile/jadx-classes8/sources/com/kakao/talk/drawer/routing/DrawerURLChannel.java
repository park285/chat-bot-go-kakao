package com.kakao.talk.drawer.routing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerRouteParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, d2 = {"Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NOT_USED", "MEDIA_EXP_MORE", "MESSAGE_MORE", "HOME_MORE", "HOME_SCHEME", "SETTING", "SETTING_PAID", "SIGNUP_TMS", "DRIVE_PROFILE", "DRIVE_SUB_INFO", "DATA_INFO", "SETTING_SUB_INFO", "MO_MEDIA_EXP", "MO_MEDIA_EXP_NOTICE", "EXPIRENOTI_SAVE_SUCCESS", "EXPIRENOTI_SAVE_ONE", "EXPIRENOTI_SAVE_CAPACITY", "EXPIRENOTI_SAVE_EXPIRED", "EXPIRENOTI_SAVE_PARTIAL", "EXPIRENOTI_VIEWALL_SAVE_SUCCESS", "EXPIRENOTI_VIEWALL_SAVE_CAPACITY", "EXPIRENOTI_VIEWALL_SAVE_EXPIRED", "EXPIRENOTI_VIEWALL_SAVE_PARTIAL", "EXPIRENOTI_LIST", "MORE_TAB", "MY_CHAT_ROOM", "EXPIRENOTI_CHAT", "VOICE_RESTORE", "VOICE_BACKUP", "TEAMCHAT_MEMBER", "TEAMCHAT_DATA", "CHAT_SETTING_EXPORTS", "SETTING_AUTO_STORAGE", "SETTING_STORAGE_DELETE_ALL", "SETTING_STORAGE_DELETE_CHATROOM", "SETTING_STORAGE", "SETTING_STORAGE_CHATROOM", "ETC", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerURLChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DrawerURLChannel[] $VALUES;
    private final String value;
    public static final DrawerURLChannel NOT_USED = new DrawerURLChannel("NOT_USED", 0, "");
    public static final DrawerURLChannel MEDIA_EXP_MORE = new DrawerURLChannel("MEDIA_EXP_MORE", 1, "media_exp_more");
    public static final DrawerURLChannel MESSAGE_MORE = new DrawerURLChannel("MESSAGE_MORE", 2, "message_more");
    public static final DrawerURLChannel HOME_MORE = new DrawerURLChannel("HOME_MORE", 3, "home_more");
    public static final DrawerURLChannel HOME_SCHEME = new DrawerURLChannel("HOME_SCHEME", 4, "homescheme");
    public static final DrawerURLChannel SETTING = new DrawerURLChannel("SETTING", 5, "setting");
    public static final DrawerURLChannel SETTING_PAID = new DrawerURLChannel("SETTING_PAID", 6, "setting_paid");
    public static final DrawerURLChannel SIGNUP_TMS = new DrawerURLChannel("SIGNUP_TMS", 7, "signuptms");
    public static final DrawerURLChannel DRIVE_PROFILE = new DrawerURLChannel("DRIVE_PROFILE", 8, "drive_profile");
    public static final DrawerURLChannel DRIVE_SUB_INFO = new DrawerURLChannel("DRIVE_SUB_INFO", 9, "drive_sub_info");
    public static final DrawerURLChannel DATA_INFO = new DrawerURLChannel("DATA_INFO", 10, "data_info");
    public static final DrawerURLChannel SETTING_SUB_INFO = new DrawerURLChannel("SETTING_SUB_INFO", 11, "setting_sub_info");
    public static final DrawerURLChannel MO_MEDIA_EXP = new DrawerURLChannel("MO_MEDIA_EXP", 12, "mo_media_exp");
    public static final DrawerURLChannel MO_MEDIA_EXP_NOTICE = new DrawerURLChannel("MO_MEDIA_EXP_NOTICE", 13, "mo_media_exp_notice");
    public static final DrawerURLChannel EXPIRENOTI_SAVE_SUCCESS = new DrawerURLChannel("EXPIRENOTI_SAVE_SUCCESS", 14, "expirenoti_save_success");
    public static final DrawerURLChannel EXPIRENOTI_SAVE_ONE = new DrawerURLChannel("EXPIRENOTI_SAVE_ONE", 15, "expirenoti_save_one");
    public static final DrawerURLChannel EXPIRENOTI_SAVE_CAPACITY = new DrawerURLChannel("EXPIRENOTI_SAVE_CAPACITY", 16, "expirenoti_save_capacity");
    public static final DrawerURLChannel EXPIRENOTI_SAVE_EXPIRED = new DrawerURLChannel("EXPIRENOTI_SAVE_EXPIRED", 17, "expirenoti_save_expired");
    public static final DrawerURLChannel EXPIRENOTI_SAVE_PARTIAL = new DrawerURLChannel("EXPIRENOTI_SAVE_PARTIAL", 18, "expirenoti_save_partial");
    public static final DrawerURLChannel EXPIRENOTI_VIEWALL_SAVE_SUCCESS = new DrawerURLChannel("EXPIRENOTI_VIEWALL_SAVE_SUCCESS", 19, "expirenoti_viewall_save_success");
    public static final DrawerURLChannel EXPIRENOTI_VIEWALL_SAVE_CAPACITY = new DrawerURLChannel("EXPIRENOTI_VIEWALL_SAVE_CAPACITY", 20, "expirenoti_viewall_save_capacity");
    public static final DrawerURLChannel EXPIRENOTI_VIEWALL_SAVE_EXPIRED = new DrawerURLChannel("EXPIRENOTI_VIEWALL_SAVE_EXPIRED", 21, "expirenoti_viewall_save_expired");
    public static final DrawerURLChannel EXPIRENOTI_VIEWALL_SAVE_PARTIAL = new DrawerURLChannel("EXPIRENOTI_VIEWALL_SAVE_PARTIAL", 22, "expirenoti_viewall_save_partial");
    public static final DrawerURLChannel EXPIRENOTI_LIST = new DrawerURLChannel("EXPIRENOTI_LIST", 23, "expirenoti_list");
    public static final DrawerURLChannel MORE_TAB = new DrawerURLChannel("MORE_TAB", 24, "moretab");
    public static final DrawerURLChannel MY_CHAT_ROOM = new DrawerURLChannel("MY_CHAT_ROOM", 25, "mychatroom");
    public static final DrawerURLChannel EXPIRENOTI_CHAT = new DrawerURLChannel("EXPIRENOTI_CHAT", 26, "expirenoti_chat");
    public static final DrawerURLChannel VOICE_RESTORE = new DrawerURLChannel("VOICE_RESTORE", 27, "voice_restore");
    public static final DrawerURLChannel VOICE_BACKUP = new DrawerURLChannel("VOICE_BACKUP", 28, "voice_backup");
    public static final DrawerURLChannel TEAMCHAT_MEMBER = new DrawerURLChannel("TEAMCHAT_MEMBER", 29, "teamchat_member");
    public static final DrawerURLChannel TEAMCHAT_DATA = new DrawerURLChannel("TEAMCHAT_DATA", 30, "teamchat_data");
    public static final DrawerURLChannel CHAT_SETTING_EXPORTS = new DrawerURLChannel("CHAT_SETTING_EXPORTS", 31, "chat_setting_exports");
    public static final DrawerURLChannel SETTING_AUTO_STORAGE = new DrawerURLChannel("SETTING_AUTO_STORAGE", 32, "setting_auto_storage");
    public static final DrawerURLChannel SETTING_STORAGE_DELETE_ALL = new DrawerURLChannel("SETTING_STORAGE_DELETE_ALL", 33, "setting_storage_delete_all");
    public static final DrawerURLChannel SETTING_STORAGE_DELETE_CHATROOM = new DrawerURLChannel("SETTING_STORAGE_DELETE_CHATROOM", 34, "setting_storage_delete_chatroom");
    public static final DrawerURLChannel SETTING_STORAGE = new DrawerURLChannel("SETTING_STORAGE", 35, "setting_storage");
    public static final DrawerURLChannel SETTING_STORAGE_CHATROOM = new DrawerURLChannel("SETTING_STORAGE_CHATROOM", 36, "setting_storage_chatroom");
    public static final DrawerURLChannel ETC = new DrawerURLChannel("ETC", 37, "etc");

    private static final /* synthetic */ DrawerURLChannel[] $values() {
        return new DrawerURLChannel[]{NOT_USED, MEDIA_EXP_MORE, MESSAGE_MORE, HOME_MORE, HOME_SCHEME, SETTING, SETTING_PAID, SIGNUP_TMS, DRIVE_PROFILE, DRIVE_SUB_INFO, DATA_INFO, SETTING_SUB_INFO, MO_MEDIA_EXP, MO_MEDIA_EXP_NOTICE, EXPIRENOTI_SAVE_SUCCESS, EXPIRENOTI_SAVE_ONE, EXPIRENOTI_SAVE_CAPACITY, EXPIRENOTI_SAVE_EXPIRED, EXPIRENOTI_SAVE_PARTIAL, EXPIRENOTI_VIEWALL_SAVE_SUCCESS, EXPIRENOTI_VIEWALL_SAVE_CAPACITY, EXPIRENOTI_VIEWALL_SAVE_EXPIRED, EXPIRENOTI_VIEWALL_SAVE_PARTIAL, EXPIRENOTI_LIST, MORE_TAB, MY_CHAT_ROOM, EXPIRENOTI_CHAT, VOICE_RESTORE, VOICE_BACKUP, TEAMCHAT_MEMBER, TEAMCHAT_DATA, CHAT_SETTING_EXPORTS, SETTING_AUTO_STORAGE, SETTING_STORAGE_DELETE_ALL, SETTING_STORAGE_DELETE_CHATROOM, SETTING_STORAGE, SETTING_STORAGE_CHATROOM, ETC};
    }

    static {
        DrawerURLChannel[] drawerURLChannelArr$values = $values();
        $VALUES = drawerURLChannelArr$values;
        $ENTRIES = EnumEntriesKt.a(drawerURLChannelArr$values);
    }

    private DrawerURLChannel(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<DrawerURLChannel> getEntries() {
        return $ENTRIES;
    }

    public static DrawerURLChannel valueOf(String str) {
        return (DrawerURLChannel) Enum.valueOf(DrawerURLChannel.class, str);
    }

    public static DrawerURLChannel[] values() {
        return (DrawerURLChannel[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
