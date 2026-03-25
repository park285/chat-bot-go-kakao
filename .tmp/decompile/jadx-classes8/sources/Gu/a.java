package Gu;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerEntryPointReferrer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"LGu/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "ShortCut", "DrawerPicker", "MemoChat", "TeamChatSetting", "More", "ChatBackup", "ChatMediaBackup", "SkipDataBackup", "DataBackup", "AppScheme", "MediaRestore", "Restore", "StorageManagement", "Menu", "RecordMore", "ChatRoomRecord", "MyDrawer", "VOICE", "Backup", "Etc", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final a ShortCut = new a("ShortCut", 0, "ls");
    public static final a DrawerPicker = new a("DrawerPicker", 1, "co");
    public static final a MemoChat = new a("MemoChat", 2, "nc");
    public static final a TeamChatSetting = new a("TeamChatSetting", 3, "tcs");
    public static final a More = new a("More", 4, "mr");
    public static final a ChatBackup = new a("ChatBackup", 5, "tb");
    public static final a ChatMediaBackup = new a("ChatMediaBackup", 6, "tmb");
    public static final a SkipDataBackup = new a("SkipDataBackup", 7, "sdb");
    public static final a DataBackup = new a("DataBackup", 8, "db");
    public static final a AppScheme = new a("AppScheme", 9, "as");
    public static final a MediaRestore = new a("MediaRestore", 10, "td");
    public static final a Restore = new a("Restore", 11, "cd");
    public static final a StorageManagement = new a("StorageManagement", 12, "s");
    public static final a Menu = new a("Menu", 13, "m");
    public static final a RecordMore = new a("RecordMore", 14, "rm");
    public static final a ChatRoomRecord = new a("ChatRoomRecord", 15, "cr");
    public static final a MyDrawer = new a("MyDrawer", 16, "m");
    public static final a VOICE = new a("VOICE", 17, "voice");
    public static final a Backup = new a("Backup", 18, "tb");
    public static final a Etc = new a("Etc", 19, "e");

    /* JADX INFO: renamed from: Gu.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: DrawerEntryPointReferrer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LGu/a$a;", "", "<init>", "()V", "", "value", "LGu/a;", "a", "(Ljava/lang/String;)LGu/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String value) {
            Object next;
            Intrinsics.j(value, "value");
            Iterator it = a.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.e(((a) next).getValue(), value)) {
                    break;
                }
            }
            return (a) next;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{ShortCut, DrawerPicker, MemoChat, TeamChatSetting, More, ChatBackup, ChatMediaBackup, SkipDataBackup, DataBackup, AppScheme, MediaRestore, Restore, StorageManagement, Menu, RecordMore, ChatRoomRecord, MyDrawer, VOICE, Backup, Etc};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        INSTANCE = new Companion(null);
    }

    private a(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
