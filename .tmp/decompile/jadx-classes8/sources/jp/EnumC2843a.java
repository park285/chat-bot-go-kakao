package jp;

import hN.q;
import java.util.Iterator;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.A;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b$\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Ljp/a;", "", "", "value", "trackerValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "NormalDirect", "NormalMulti", "PlusDirect", "SecretDirect", "SecretMulti", "OpenDirect", "OpenMulti", "Memo", "Mms", "PlusList", "ItemDetail", "KeywordLogList", "ThreadList", "Ad", "GlobalAd", "EventRoom", "SilentChatRoom", "ChatWidget", "OpenLinkTextBanner", "CallItem", "PartnerChat", "ExpiringMedia", "SocialNotification", "OpenChatListEmpty", "EmptyChatList", "Kanana", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2843a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2843a[] $VALUES;
    public static final EnumC2843a Ad;
    public static final EnumC2843a CallItem;
    public static final EnumC2843a ChatWidget;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final EnumC2843a EmptyChatList;
    public static final EnumC2843a EventRoom;
    public static final EnumC2843a ExpiringMedia;
    public static final EnumC2843a GlobalAd;
    public static final EnumC2843a ItemDetail;
    public static final EnumC2843a Kanana;

    @Deprecated
    public static final EnumC2843a KeywordLogList;
    public static final EnumC2843a Memo;

    @Deprecated
    public static final EnumC2843a Mms;
    public static final EnumC2843a OpenChatListEmpty;
    public static final EnumC2843a OpenDirect;
    public static final EnumC2843a OpenLinkTextBanner;
    public static final EnumC2843a OpenMulti;
    public static final EnumC2843a PartnerChat;

    @Deprecated
    public static final EnumC2843a PlusList;
    public static final EnumC2843a SilentChatRoom;
    public static final EnumC2843a SocialNotification;
    public static final EnumC2843a ThreadList;
    private static final Set<EnumC2843a> openChats;
    private final String trackerValue;
    private final String value;
    public static final EnumC2843a NormalDirect = new EnumC2843a("NormalDirect", 0, "DirectChat", "d");
    public static final EnumC2843a NormalMulti = new EnumC2843a("NormalMulti", 1, "MultiChat", "m");
    public static final EnumC2843a PlusDirect = new EnumC2843a("PlusDirect", 2, "PlusChat", "p");
    public static final EnumC2843a SecretDirect = new EnumC2843a("SecretDirect", 3, "SDirectChat", "sd");
    public static final EnumC2843a SecretMulti = new EnumC2843a("SecretMulti", 4, "SMultiChat", "sm");

    /* JADX INFO: renamed from: jp.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomType.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/a$a;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "d", "(Lhp/t;)Ljava/lang/String;", "", "hasFriend", "e", "(Lhp/t;Z)Ljava/lang/String;", "Ljp/a;", "type", "b", "(Ljp/a;)Ljava/lang/String;", "value", "a", "(Ljava/lang/String;)Ljp/a;", "", "openChats", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final EnumC2843a a(String value) {
            Object next;
            Iterator it = EnumC2843a.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.e(((EnumC2843a) next).getValue(), value)) {
                    break;
                }
            }
            return (EnumC2843a) next;
        }

        public final String b(EnumC2843a type) {
            Intrinsics.j(type, "type");
            return type.trackerValue;
        }

        public final Set<EnumC2843a> c() {
            return EnumC2843a.openChats;
        }

        @JvmStatic
        public final String d(C2730t chatRoom) {
            if (chatRoom == null) {
                return null;
            }
            return chatRoom.H2() ? "t" : chatRoom.k2() ? "mp" : q.y().h(chatRoom) ? "otd" : q.y().i(chatRoom) ? "ot" : chatRoom.q2() ? "oc" : chatRoom.y1().trackerValue;
        }

        public final String e(C2730t chatRoom, boolean hasFriend) {
            if (chatRoom == null) {
                return null;
            }
            return chatRoom.H2() ? "t" : chatRoom.l2(hasFriend) ? "mp" : q.y().h(chatRoom) ? "otd" : q.y().i(chatRoom) ? "ot" : chatRoom.q2() ? "oc" : chatRoom.y1().trackerValue;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC2843a[] $values() {
        return new EnumC2843a[]{NormalDirect, NormalMulti, PlusDirect, SecretDirect, SecretMulti, OpenDirect, OpenMulti, Memo, Mms, PlusList, ItemDetail, KeywordLogList, ThreadList, Ad, GlobalAd, EventRoom, SilentChatRoom, ChatWidget, OpenLinkTextBanner, CallItem, PartnerChat, ExpiringMedia, SocialNotification, OpenChatListEmpty, EmptyChatList, Kanana};
    }

    static {
        EnumC2843a enumC2843a = new EnumC2843a("OpenDirect", 5, "OD", "od");
        OpenDirect = enumC2843a;
        EnumC2843a enumC2843a2 = new EnumC2843a("OpenMulti", 6, "OM", "om");
        OpenMulti = enumC2843a2;
        Memo = new EnumC2843a("Memo", 7, "MemoChat", "me");
        Mms = new EnumC2843a("Mms", 8, "MmsChat", "ms");
        PlusList = new EnumC2843a("PlusList", 9, "PlusChatList", "pf");
        ItemDetail = new EnumC2843a("ItemDetail", 10, "ItemDetailChat", "itemDetail");
        KeywordLogList = new EnumC2843a("KeywordLogList", 11, "KeywordLogList", "kl");
        ThreadList = new EnumC2843a("ThreadList", 12, "ThreadList", "th");
        Ad = new EnumC2843a("Ad", 13, "Ad", "Ad");
        GlobalAd = new EnumC2843a("GlobalAd", 14, "GlobalAd", "GlobalAd");
        EventRoom = new EnumC2843a("EventRoom", 15, "EventRoom", "EventRoom");
        SilentChatRoom = new EnumC2843a("SilentChatRoom", 16, "StorageBox", "sc");
        ChatWidget = new EnumC2843a("ChatWidget", 17, "ChatWidget", "CBT_ChatWidget");
        OpenLinkTextBanner = new EnumC2843a("OpenLinkTextBanner", 18, "OpenLinkTextBanner", "OpenLinkTextBanner");
        CallItem = new EnumC2843a("CallItem", 19, "CallItem", "rc");
        PartnerChat = new EnumC2843a("PartnerChat", 20, "PartnerChat", "pc");
        ExpiringMedia = new EnumC2843a("ExpiringMedia", 21, "ExpiringMedia", "mn");
        SocialNotification = new EnumC2843a("SocialNotification", 22, "SocialNotification", "an");
        OpenChatListEmpty = new EnumC2843a("OpenChatListEmpty", 23, "OpenChatListEmpty", "");
        EmptyChatList = new EnumC2843a("EmptyChatList", 24, "EmptyChatList", "");
        Kanana = new EnumC2843a("Kanana", 25, "Kanana", "ka");
        EnumC2843a[] enumC2843aArr$values = $values();
        $VALUES = enumC2843aArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2843aArr$values);
        INSTANCE = new Companion(null);
        openChats = A.j(new EnumC2843a[]{enumC2843a, enumC2843a2});
    }

    private EnumC2843a(String str, int i, String str2, String str3) {
        this.value = str2;
        this.trackerValue = str3;
    }

    @JvmStatic
    public static final EnumC2843a convert(String str) {
        return INSTANCE.a(str);
    }

    public static EnumEntries<EnumC2843a> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final String getTrackerValue(C2730t c2730t) {
        return INSTANCE.d(c2730t);
    }

    public static EnumC2843a valueOf(String str) {
        return (EnumC2843a) Enum.valueOf(EnumC2843a.class, str);
    }

    public static EnumC2843a[] values() {
        return (EnumC2843a[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
