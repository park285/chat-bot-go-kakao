package un;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.v;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UniversalThemedDrawableManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bF\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B3\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bL¨\u0006M"}, d2 = {"Lun/c;", "", "", "key", "", "lightResourceId", "darkResourceId", "Lun/a;", "tintColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/Integer;Lun/a;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "I", "getLightResourceId", "()I", "Ljava/lang/Integer;", "getDarkResourceId", "()Ljava/lang/Integer;", "Lun/a;", "getTintColor", "()Lun/a;", "Companion", "a", "UNIVERSAL_ICO_ARROW", "UNIVERSAL_ICO_DISCOUNT", "UNIVERSAL_ICO_FRIEND", "UNIVERSAL_ICO_LIKE", "UNIVERSAL_ICO_MUSIC_ALBUM", "UNIVERSAL_ICO_MUSIC_PLAYLIST", "UNIVERSAL_ICO_MUSIC_SONG", "UNIVERSAL_ICO_REPLY", "UNIVERSAL_ICO_SHARE", "UNIVERSAL_ICO_SHARP", "UNIVERSAL_ICO_VIEW", "UNIVERSAL_ICO_STAR", "UNIVERSAL_ICO_STAR_RED", "UNIVERSAL_ICO_OPENCHAT", "UNIVERSAL_ICO_BULLET", "UNIVERSAL_ICO_BULLET_WHITE", "UNIVERSAL_ICO_BULLET_BLACK", "UNIVERSAL_ICO_UPPER", "UNIVERSAL_ICO_UP", "UNIVERSAL_ICO_UNCHANGED", "UNIVERSAL_ICO_DOWN", "UNIVERSAL_ICO_LOWER", "UNIVERSAL_ICO_COUPON_M", "UNIVERSAL_ICO_COUPON_S", "UNIVERSAL_ICO_ADDCH", "UNIVERSAL_LIVE_M", "UNIVERSAL_LIVE_S", "UNIVERSAL_MUSIC_PLAY", "UNIVERSAL_MUSIC_SAVE", "UNIVERSAL_VIDEO_PLAY_M", "UNIVERSAL_VIDEO_PLAY_S", "UNIVERSAL_BG_GRADIENT", "UNIVERSAL_ICO_CAUTION", "UNIVERSAL_ICO_KANANA", "UNIVERSAL_ICO_19", "UNIVERSAL_BTN_CTA", "UNIVERSAL_ICO_CANCELLEDSCHEDULE", "UNIVERSAL_ICO_SCHEDULE", "UNIVERSAL_ICO_TODO", "UNIVERSAL_ICO_MESSAGE", "UNIVERSAL_ICO_TEAMCHAT", "UNIVERSAL_ICO_STAR_00", "UNIVERSAL_ICO_STAR_01", "UNIVERSAL_ICO_STAR_02", "UNIVERSAL_ICO_STAR_03", "UNIVERSAL_ICO_STAR_04", "UNIVERSAL_ICO_STAR_05", "UNIVERSAL_ICO_STAR_06", "UNIVERSAL_ICO_STAR_07", "UNIVERSAL_ICO_STAR_08", "UNIVERSAL_ICO_STAR_09", "UNIVERSAL_ICO_STAR_10", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final c UNIVERSAL_BG_GRADIENT;
    public static final c UNIVERSAL_BTN_CTA;
    public static final c UNIVERSAL_ICO_19;
    public static final c UNIVERSAL_ICO_ADDCH;
    public static final c UNIVERSAL_ICO_ARROW;
    public static final c UNIVERSAL_ICO_BULLET;
    public static final c UNIVERSAL_ICO_BULLET_BLACK;
    public static final c UNIVERSAL_ICO_BULLET_WHITE;
    public static final c UNIVERSAL_ICO_CANCELLEDSCHEDULE;
    public static final c UNIVERSAL_ICO_CAUTION;
    public static final c UNIVERSAL_ICO_COUPON_M;
    public static final c UNIVERSAL_ICO_COUPON_S;
    public static final c UNIVERSAL_ICO_DISCOUNT;
    public static final c UNIVERSAL_ICO_DOWN;
    public static final c UNIVERSAL_ICO_FRIEND;
    public static final c UNIVERSAL_ICO_KANANA;
    public static final c UNIVERSAL_ICO_LIKE;
    public static final c UNIVERSAL_ICO_LOWER;
    public static final c UNIVERSAL_ICO_MESSAGE;
    public static final c UNIVERSAL_ICO_MUSIC_ALBUM;
    public static final c UNIVERSAL_ICO_MUSIC_PLAYLIST;
    public static final c UNIVERSAL_ICO_MUSIC_SONG;
    public static final c UNIVERSAL_ICO_OPENCHAT;
    public static final c UNIVERSAL_ICO_REPLY;
    public static final c UNIVERSAL_ICO_SCHEDULE;
    public static final c UNIVERSAL_ICO_SHARE;
    public static final c UNIVERSAL_ICO_SHARP;
    public static final c UNIVERSAL_ICO_STAR;
    public static final c UNIVERSAL_ICO_STAR_00;
    public static final c UNIVERSAL_ICO_STAR_01;
    public static final c UNIVERSAL_ICO_STAR_02;
    public static final c UNIVERSAL_ICO_STAR_03;
    public static final c UNIVERSAL_ICO_STAR_04;
    public static final c UNIVERSAL_ICO_STAR_05;
    public static final c UNIVERSAL_ICO_STAR_06;
    public static final c UNIVERSAL_ICO_STAR_07;
    public static final c UNIVERSAL_ICO_STAR_08;
    public static final c UNIVERSAL_ICO_STAR_09;
    public static final c UNIVERSAL_ICO_STAR_10;
    public static final c UNIVERSAL_ICO_STAR_RED;
    public static final c UNIVERSAL_ICO_TEAMCHAT;
    public static final c UNIVERSAL_ICO_TODO;
    public static final c UNIVERSAL_ICO_UNCHANGED;
    public static final c UNIVERSAL_ICO_UP;
    public static final c UNIVERSAL_ICO_UPPER;
    public static final c UNIVERSAL_ICO_VIEW;
    public static final c UNIVERSAL_LIVE_M;
    public static final c UNIVERSAL_LIVE_S;
    public static final c UNIVERSAL_MUSIC_PLAY;
    public static final c UNIVERSAL_MUSIC_SAVE;
    public static final c UNIVERSAL_VIDEO_PLAY_M;
    public static final c UNIVERSAL_VIDEO_PLAY_S;
    private static final Map<String, c> map;
    private final Integer darkResourceId;
    private final String key;
    private final int lightResourceId;
    private final a tintColor;

    /* JADX INFO: renamed from: un.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UniversalThemedDrawableManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lun/c$a;", "", "<init>", "()V", "", "str", "Lun/c;", "a", "(Ljava/lang/String;)Lun/c;", "", "map", "Ljava/util/Map;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(String str) {
            String lowerCase;
            String string;
            if (str == null || (string = StringsKt__StringsKt.K1(str).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.i(lowerCase, "toLowerCase(...)");
            }
            return (c) c.map.get(lowerCase);
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{UNIVERSAL_ICO_ARROW, UNIVERSAL_ICO_DISCOUNT, UNIVERSAL_ICO_FRIEND, UNIVERSAL_ICO_LIKE, UNIVERSAL_ICO_MUSIC_ALBUM, UNIVERSAL_ICO_MUSIC_PLAYLIST, UNIVERSAL_ICO_MUSIC_SONG, UNIVERSAL_ICO_REPLY, UNIVERSAL_ICO_SHARE, UNIVERSAL_ICO_SHARP, UNIVERSAL_ICO_VIEW, UNIVERSAL_ICO_STAR, UNIVERSAL_ICO_STAR_RED, UNIVERSAL_ICO_OPENCHAT, UNIVERSAL_ICO_BULLET, UNIVERSAL_ICO_BULLET_WHITE, UNIVERSAL_ICO_BULLET_BLACK, UNIVERSAL_ICO_UPPER, UNIVERSAL_ICO_UP, UNIVERSAL_ICO_UNCHANGED, UNIVERSAL_ICO_DOWN, UNIVERSAL_ICO_LOWER, UNIVERSAL_ICO_COUPON_M, UNIVERSAL_ICO_COUPON_S, UNIVERSAL_ICO_ADDCH, UNIVERSAL_LIVE_M, UNIVERSAL_LIVE_S, UNIVERSAL_MUSIC_PLAY, UNIVERSAL_MUSIC_SAVE, UNIVERSAL_VIDEO_PLAY_M, UNIVERSAL_VIDEO_PLAY_S, UNIVERSAL_BG_GRADIENT, UNIVERSAL_ICO_CAUTION, UNIVERSAL_ICO_KANANA, UNIVERSAL_ICO_19, UNIVERSAL_BTN_CTA, UNIVERSAL_ICO_CANCELLEDSCHEDULE, UNIVERSAL_ICO_SCHEDULE, UNIVERSAL_ICO_TODO, UNIVERSAL_ICO_MESSAGE, UNIVERSAL_ICO_TEAMCHAT, UNIVERSAL_ICO_STAR_00, UNIVERSAL_ICO_STAR_01, UNIVERSAL_ICO_STAR_02, UNIVERSAL_ICO_STAR_03, UNIVERSAL_ICO_STAR_04, UNIVERSAL_ICO_STAR_05, UNIVERSAL_ICO_STAR_06, UNIVERSAL_ICO_STAR_07, UNIVERSAL_ICO_STAR_08, UNIVERSAL_ICO_STAR_09, UNIVERSAL_ICO_STAR_10};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a aVar = a.GRAY_550;
        UNIVERSAL_ICO_ARROW = new c("UNIVERSAL_ICO_ARROW", 0, "universal_ico_arrow", 2131236119, null, aVar, 4, null);
        a aVar2 = a.RED_500;
        UNIVERSAL_ICO_DISCOUNT = new c("UNIVERSAL_ICO_DISCOUNT", 1, "universal_ico_discount", 2131236126, null, aVar2, 4, null);
        int i = 4;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Integer num = null;
        UNIVERSAL_ICO_FRIEND = new c("UNIVERSAL_ICO_FRIEND", 2, "universal_ico_friend", 2131236128, num, aVar, i, defaultConstructorMarker);
        UNIVERSAL_ICO_LIKE = new c("UNIVERSAL_ICO_LIKE", 3, "universal_ico_like", 2131236130, num, aVar, i, defaultConstructorMarker);
        UNIVERSAL_ICO_MUSIC_ALBUM = new c("UNIVERSAL_ICO_MUSIC_ALBUM", 4, "universal_ico_music_album", 2131236134, num, aVar, i, defaultConstructorMarker);
        UNIVERSAL_ICO_MUSIC_PLAYLIST = new c("UNIVERSAL_ICO_MUSIC_PLAYLIST", 5, "universal_ico_music_playlist", 2131236135, num, aVar, i, defaultConstructorMarker);
        UNIVERSAL_ICO_MUSIC_SONG = new c("UNIVERSAL_ICO_MUSIC_SONG", 6, "universal_ico_music_song", 2131236136, num, aVar, i, defaultConstructorMarker);
        UNIVERSAL_ICO_REPLY = new c("UNIVERSAL_ICO_REPLY", 7, "universal_ico_reply", 2131236138, num, aVar, i, defaultConstructorMarker);
        UNIVERSAL_ICO_SHARE = new c("UNIVERSAL_ICO_SHARE", 8, "universal_ico_share", 2131236141, num, aVar, i, defaultConstructorMarker);
        a aVar3 = a.GRAY_900;
        UNIVERSAL_ICO_SHARP = new c("UNIVERSAL_ICO_SHARP", 9, "universal_ico_sharp", 2131236142, null, aVar3, 4, null);
        UNIVERSAL_ICO_VIEW = new c("UNIVERSAL_ICO_VIEW", 10, "universal_ico_view", 2131236173, num, aVar, i, defaultConstructorMarker);
        UNIVERSAL_ICO_STAR = new c("UNIVERSAL_ICO_STAR", 11, "universal_ico_star", 2131236143, num, aVar, i, defaultConstructorMarker);
        Integer num2 = null;
        UNIVERSAL_ICO_STAR_RED = new c("UNIVERSAL_ICO_STAR_RED", 12, "universal_ico_star_red", 2131236143, num2, aVar2, 4, null);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        UNIVERSAL_ICO_OPENCHAT = new c("UNIVERSAL_ICO_OPENCHAT", 13, "universal_ico_openchat", 2131236137, null, aVar3, 4, defaultConstructorMarker2);
        UNIVERSAL_ICO_BULLET = new c("UNIVERSAL_ICO_BULLET", 14, "universal_ico_bullet", 2131236120, num, aVar, i, null);
        UNIVERSAL_ICO_BULLET_WHITE = new c("UNIVERSAL_ICO_BULLET_WHITE", 15, "universal_ico_bullet_white", 2131236120, null, a.LIGHTWHITE_000, 4, null);
        UNIVERSAL_ICO_BULLET_BLACK = new c("UNIVERSAL_ICO_BULLET_BLACK", 16, "universal_ico_bullet_black", 2131236120, null, a.LIGHTGRAY_900, 4, defaultConstructorMarker2);
        int i2 = 4;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        UNIVERSAL_ICO_UPPER = new c("UNIVERSAL_ICO_UPPER", 17, "universal_ico_upper", 2131236172, num2, aVar2, i2, defaultConstructorMarker3);
        UNIVERSAL_ICO_UP = new c("UNIVERSAL_ICO_UP", 18, "universal_ico_up", 2131236171, num2, aVar2, i2, defaultConstructorMarker3);
        UNIVERSAL_ICO_UNCHANGED = new c("UNIVERSAL_ICO_UNCHANGED", 19, "universal_ico_unchanged", 2131236170, num, aVar, i, null);
        a aVar4 = a.BLUE_500;
        UNIVERSAL_ICO_DOWN = new c("UNIVERSAL_ICO_DOWN", 20, "universal_ico_down", 2131236127, null, aVar4, 4, null);
        int i3 = 4;
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        Integer num3 = null;
        UNIVERSAL_ICO_LOWER = new c("UNIVERSAL_ICO_LOWER", 21, "universal_ico_lower", 2131236131, num3, aVar4, i3, defaultConstructorMarker4);
        UNIVERSAL_ICO_COUPON_M = new c("UNIVERSAL_ICO_COUPON_M", 22, "universal_ico_coupon_m", 2131236124, num3, aVar4, i3, defaultConstructorMarker4);
        UNIVERSAL_ICO_COUPON_S = new c("UNIVERSAL_ICO_COUPON_S", 23, "universal_ico_coupon_s", 2131236125, num3, aVar4, i3, defaultConstructorMarker4);
        UNIVERSAL_ICO_ADDCH = new c("UNIVERSAL_ICO_ADDCH", 24, "universal_ico_addch", 2131236118, null, null, 12, null);
        Object[] objArr = null == true ? 1 : 0;
        UNIVERSAL_LIVE_M = new c("UNIVERSAL_LIVE_M", 25, "universal_live_m", 2131236174, objArr, null, 12, null);
        Object[] objArr2 = null == true ? 1 : 0;
        UNIVERSAL_LIVE_S = new c("UNIVERSAL_LIVE_S", 26, "universal_live_s", 2131236175, objArr2, null, 12, num2);
        Object[] objArr3 = null == true ? 1 : 0;
        UNIVERSAL_MUSIC_PLAY = new c("UNIVERSAL_MUSIC_PLAY", 27, "universal_music_play", 2131236176, objArr3, null, 12, null);
        Object[] objArr4 = null == true ? 1 : 0;
        UNIVERSAL_MUSIC_SAVE = new c("UNIVERSAL_MUSIC_SAVE", 28, "universal_music_save", 2131236177, objArr4, null, 12, null);
        a aVar5 = null;
        UNIVERSAL_VIDEO_PLAY_M = new c("UNIVERSAL_VIDEO_PLAY_M", 29, "universal_video_play_m", 2131236178, null == true ? 1 : 0, aVar5, 12, defaultConstructorMarker3);
        UNIVERSAL_VIDEO_PLAY_S = new c("UNIVERSAL_VIDEO_PLAY_S", 30, "universal_video_play_s", 2131236179, null, null, 12, null);
        Object[] objArr5 = null == true ? 1 : 0;
        UNIVERSAL_BG_GRADIENT = new c("UNIVERSAL_BG_GRADIENT", 31, "universal_bg_gradient", 2131236113, objArr5, null, 12, null);
        Object[] objArr6 = null == true ? 1 : 0;
        UNIVERSAL_ICO_CAUTION = new c("UNIVERSAL_ICO_CAUTION", 32, "universal_ico_caution", 2131236123, objArr6, null, 12, null);
        Object[] objArr7 = null == true ? 1 : 0;
        UNIVERSAL_ICO_KANANA = new c("UNIVERSAL_ICO_KANANA", 33, "universal_ico_kanana", 2131236129, objArr7, null, 12, null);
        UNIVERSAL_ICO_19 = new c("UNIVERSAL_ICO_19", 34, "universal_ico_19", 2131236116, 2131236117, null, 8, null);
        UNIVERSAL_BTN_CTA = new c("UNIVERSAL_BTN_CTA", 35, "universal_btn_cta", 2131236114, 2131236115, null, 8, null);
        UNIVERSAL_ICO_CANCELLEDSCHEDULE = new c("UNIVERSAL_ICO_CANCELLEDSCHEDULE", 36, "universal_ico_cancelledschedule", 2131236121, 2131236122, null, 8, null == true ? 1 : 0);
        UNIVERSAL_ICO_SCHEDULE = new c("UNIVERSAL_ICO_SCHEDULE", 37, "universal_ico_schedule", 2131236139, 2131236140, null, 8, aVar5);
        UNIVERSAL_ICO_TODO = new c("UNIVERSAL_ICO_TODO", 38, "universal_ico_todo", 2131236168, 2131236169, null, 8, null);
        a aVar6 = null;
        UNIVERSAL_ICO_MESSAGE = new c("UNIVERSAL_ICO_MESSAGE", 39, "universal_ico_message", 2131236132, 2131236133, aVar6, 8, defaultConstructorMarker3);
        UNIVERSAL_ICO_TEAMCHAT = new c("UNIVERSAL_ICO_TEAMCHAT", 40, "universal_ico_teamchat", 2131236166, 2131236167, null, 8, null);
        UNIVERSAL_ICO_STAR_00 = new c("UNIVERSAL_ICO_STAR_00", 41, "universal_ico_star_00", 2131236144, 2131236145, null, 8, null);
        UNIVERSAL_ICO_STAR_01 = new c("UNIVERSAL_ICO_STAR_01", 42, "universal_ico_star_01", 2131236146, 2131236147, null, 8, null);
        UNIVERSAL_ICO_STAR_02 = new c("UNIVERSAL_ICO_STAR_02", 43, "universal_ico_star_02", 2131236148, 2131236149, null, 8, null);
        UNIVERSAL_ICO_STAR_03 = new c("UNIVERSAL_ICO_STAR_03", 44, "universal_ico_star_03", 2131236150, 2131236151, null, 8, null);
        UNIVERSAL_ICO_STAR_04 = new c("UNIVERSAL_ICO_STAR_04", 45, "universal_ico_star_04", 2131236152, 2131236153, null, 8, null);
        UNIVERSAL_ICO_STAR_05 = new c("UNIVERSAL_ICO_STAR_05", 46, "universal_ico_star_05", 2131236154, 2131236155, null, 8, null);
        UNIVERSAL_ICO_STAR_06 = new c("UNIVERSAL_ICO_STAR_06", 47, "universal_ico_star_06", 2131236156, 2131236157, null, 8, aVar6);
        UNIVERSAL_ICO_STAR_07 = new c("UNIVERSAL_ICO_STAR_07", 48, "universal_ico_star_07", 2131236158, 2131236159, null, 8, null);
        UNIVERSAL_ICO_STAR_08 = new c("UNIVERSAL_ICO_STAR_08", 49, "universal_ico_star_08", 2131236160, 2131236161, null, 8, defaultConstructorMarker3);
        UNIVERSAL_ICO_STAR_09 = new c("UNIVERSAL_ICO_STAR_09", 50, "universal_ico_star_09", 2131236162, 2131236163, null, 8, null);
        UNIVERSAL_ICO_STAR_10 = new c("UNIVERSAL_ICO_STAR_10", 51, "universal_ico_star_10", 2131236164, 2131236165, null, 8, null);
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = EnumEntriesKt.a(cVarArr$values);
        INSTANCE = new Companion(null);
        EnumEntries<c> entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.b.h(v.e(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10)), 16));
        for (Object obj : entries) {
            String lowerCase = ((c) obj).key.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            linkedHashMap.put(lowerCase, obj);
        }
        map = linkedHashMap;
    }

    private c(String str, int i, String str2, int i2, Integer num, a aVar) {
        this.key = str2;
        this.lightResourceId = i2;
        this.darkResourceId = num;
        this.tintColor = aVar;
    }

    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final Integer getDarkResourceId() {
        return this.darkResourceId;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getLightResourceId() {
        return this.lightResourceId;
    }

    public final a getTintColor() {
        return this.tintColor;
    }

    public /* synthetic */ c(String str, int i, String str2, int i2, Integer num, a aVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, i2, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? null : aVar);
    }
}
