package ry0;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: Vp.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\u0006J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0012\u0010\u0010J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0013H¦@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LVp/e;", "", "", "text", "", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "version", "c", "LVp/e$b;", "type", "Luy0/g;", "", "f", "(LVp/e$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(LVp/e$b;)Z", "b", "e", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1137e {

    /* JADX INFO: renamed from: Vp.e$a */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: Vp.e$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Feature$isOffWithBlocking$1", f = "Feature.kt", l = {32, 32}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1137e D;
            public final /* synthetic */ b E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(InterfaceC1137e interfaceC1137e, b bVar, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = interfaceC1137e;
                this.E = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    InterfaceC1137e interfaceC1137e = this.D;
                    b bVar = this.E;
                    this.C = 1;
                    obj = interfaceC1137e.b(bVar, this);
                    if (obj != objF) {
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    return obj;
                }
                ResultKt.b(obj);
                this.C = 2;
                Object objG = i.G((g) obj, this);
                return objG == objF ? objF : objG;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.e$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Feature.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Feature$isOnWithBlocking$1", f = "Feature.kt", l = {28, 28}, m = "invokeSuspend")
        public static final class C1138b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1137e D;
            public final /* synthetic */ b E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1138b(InterfaceC1137e interfaceC1137e, b bVar, Continuation<? super C1138b> continuation) {
                super(2, continuation);
                this.D = interfaceC1137e;
                this.E = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1138b(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    InterfaceC1137e interfaceC1137e = this.D;
                    b bVar = this.E;
                    this.C = 1;
                    obj = interfaceC1137e.f(bVar, this);
                    if (obj != objF) {
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    return obj;
                }
                ResultKt.b(obj);
                this.C = 2;
                Object objG = i.G((g) obj, this);
                return objG == objF ? objF : objG;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        @Deprecated
        public static boolean a(InterfaceC1137e interfaceC1137e, b bVar) {
            Intrinsics.j(bVar, "type");
            return ((Boolean) i.f((CoroutineContext) null, new M(interfaceC1137e, bVar, null), 1, (Object) null)).booleanValue();
        }

        @Deprecated
        public static boolean b(InterfaceC1137e interfaceC1137e, b bVar) {
            Intrinsics.j(bVar, "type");
            return ((Boolean) i.f((CoroutineContext) null, new C1138b(interfaceC1137e, bVar, null), 1, (Object) null)).booleanValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Vp.e$b */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(¨\u0006)"}, d2 = {"LVp/e$b;", "", "", "key", "", "defaultValue", "versionString", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "Z", "getDefaultValue", "()Z", "getVersionString", "FRIEND_TAB_BIZ_BOARD_DISABLED", "GLOBAL_TAB_BANNER_DISABLED", "OPEN_CHAT_PROFILE_PAY_DISABLED", "OPEN_CHAT_ROOM_PAY_DISABLED", "OPEN_CHAT_GROUP_ROOM_PAY_DISABLED", "USER_ACCESS_PERMIT_ENABLED", "SUSPECTED_IMPOSTOR_PROFILE_DISABLED", "UPDATED_FRIENDS_AD_DISABLED", "PUNG_FRIEND_TAG_DISABLED", "COLLECT_NETWORK_ERRORS", "FRIEND_BY_PHONE_NUMBER_PROMOTION_DISABLED", "CHATBUBBLE_VIEWABLE_IMPR_DISABLED", "CHAT_TAB_BIZ_BOARD_DISABLED", "ORIGINAL_QUALITY_DISABLED", "KAKAO_UNIFIED_TERMS_DISABLED", "SHARE_LOCATION_IN_KAKAOMAP_DISABLED", "FRIEND_TAB_GIFT_ICON_ENABLED", "SHORTFORM_TAB_DISABLED", "KAKAO_STORY_FETCH_DISABLED", "LANDING_PROFILE_FROM_COMMENT_DISABLED", "LANDING_PROFILE_FROM_LIKE_DISABLED", "CHATGPT_FOR_KAKAO_DISABLED", "NORMAL_CHAT_ROOM_COMMENT_DISABLED", "OPEN_CHAT_ROOM_COMMENT_DISABLED", "SCRAP_BUBBLE_ONLY_DISABLED", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final boolean defaultValue;
        private final String key;
        private final String versionString;
        public static final b FRIEND_TAB_BIZ_BOARD_DISABLED = new b("FRIEND_TAB_BIZ_BOARD_DISABLED", 0, "friend_tab_biz_board_disabled", false, "9.5.0");
        public static final b GLOBAL_TAB_BANNER_DISABLED = new b("GLOBAL_TAB_BANNER_DISABLED", 1, "global_tab_banner_disabled", true, "9.5.5");
        public static final b OPEN_CHAT_PROFILE_PAY_DISABLED = new b("OPEN_CHAT_PROFILE_PAY_DISABLED", 2, "open_chat_profile_pay_disabled", true, "9.8.5");
        public static final b OPEN_CHAT_ROOM_PAY_DISABLED = new b("OPEN_CHAT_ROOM_PAY_DISABLED", 3, "open_chat_room_pay_disabled", true, "9.8.5");
        public static final b OPEN_CHAT_GROUP_ROOM_PAY_DISABLED = new b("OPEN_CHAT_GROUP_ROOM_PAY_DISABLED", 4, "open_chat_group_room_pay_disabled", true, "9.8.5");
        public static final b USER_ACCESS_PERMIT_ENABLED = new b("USER_ACCESS_PERMIT_ENABLED", 5, "user_access_permit_enabled", false, "10.4.5");
        public static final b SUSPECTED_IMPOSTOR_PROFILE_DISABLED = new b("SUSPECTED_IMPOSTOR_PROFILE_DISABLED", 6, "suspected_impostor_profile_disabled", false, "11.0.0");
        public static final b UPDATED_FRIENDS_AD_DISABLED = new b("UPDATED_FRIENDS_AD_DISABLED", 7, "updated_friends_ad_disabled", false, "11.2.0");
        public static final b PUNG_FRIEND_TAG_DISABLED = new b("PUNG_FRIEND_TAG_DISABLED", 8, "pung_friend_tag_disabled", false, "11.3.0");
        public static final b COLLECT_NETWORK_ERRORS = new b("COLLECT_NETWORK_ERRORS", 9, "collect_network_errors", false, "11.3.0");
        public static final b FRIEND_BY_PHONE_NUMBER_PROMOTION_DISABLED = new b("FRIEND_BY_PHONE_NUMBER_PROMOTION_DISABLED", 10, "friend_by_phone_number_promotion_disabled", false, "11.4.0");
        public static final b CHATBUBBLE_VIEWABLE_IMPR_DISABLED = new b("CHATBUBBLE_VIEWABLE_IMPR_DISABLED", 11, "chatbubble_viewable_impr_disabled", false, "25.2.0");
        public static final b CHAT_TAB_BIZ_BOARD_DISABLED = new b("CHAT_TAB_BIZ_BOARD_DISABLED", 12, "chat_tab_biz_board_disabled", false, "25.4.0");
        public static final b ORIGINAL_QUALITY_DISABLED = new b("ORIGINAL_QUALITY_DISABLED", 13, "original_quality_disabled", true, "25.5.0");
        public static final b KAKAO_UNIFIED_TERMS_DISABLED = new b("KAKAO_UNIFIED_TERMS_DISABLED", 14, "kakao_unified_terms_disabled", true, "25.6.0");
        public static final b SHARE_LOCATION_IN_KAKAOMAP_DISABLED = new b("SHARE_LOCATION_IN_KAKAOMAP_DISABLED", 15, "share_location_in_kakaomap_disabled", true, "25.7.0");
        public static final b FRIEND_TAB_GIFT_ICON_ENABLED = new b("FRIEND_TAB_GIFT_ICON_ENABLED", 16, "friendtab_gift_shortcut_enabled", false, "25.7.0");
        public static final b SHORTFORM_TAB_DISABLED = new b("SHORTFORM_TAB_DISABLED", 17, "shortform_tab_disabled", true, "25.8.0");
        public static final b KAKAO_STORY_FETCH_DISABLED = new b("KAKAO_STORY_FETCH_DISABLED", 18, "kakao_story_fetch_disabled", true, "25.8.0");
        public static final b LANDING_PROFILE_FROM_COMMENT_DISABLED = new b("LANDING_PROFILE_FROM_COMMENT_DISABLED", 19, "landing_profile_from_comment_disabled", true, "25.8.0");
        public static final b LANDING_PROFILE_FROM_LIKE_DISABLED = new b("LANDING_PROFILE_FROM_LIKE_DISABLED", 20, "landing_profile_from_like_disabled", true, "25.8.0");
        public static final b CHATGPT_FOR_KAKAO_DISABLED = new b("CHATGPT_FOR_KAKAO_DISABLED", 21, "chatgpt_for_kakao_disabled", true, "25.9.0");
        public static final b NORMAL_CHAT_ROOM_COMMENT_DISABLED = new b("NORMAL_CHAT_ROOM_COMMENT_DISABLED", 22, "normal_chat_room_comment_disabled", true, "25.9.0");
        public static final b OPEN_CHAT_ROOM_COMMENT_DISABLED = new b("OPEN_CHAT_ROOM_COMMENT_DISABLED", 23, "open_chat_room_comment_disabled", true, "25.9.0");
        public static final b SCRAP_BUBBLE_ONLY_DISABLED = new b("SCRAP_BUBBLE_ONLY_DISABLED", 24, "scrapbubble_only_disabled", false, "25.9.0");

        private static final /* synthetic */ b[] $values() {
            return new b[]{FRIEND_TAB_BIZ_BOARD_DISABLED, GLOBAL_TAB_BANNER_DISABLED, OPEN_CHAT_PROFILE_PAY_DISABLED, OPEN_CHAT_ROOM_PAY_DISABLED, OPEN_CHAT_GROUP_ROOM_PAY_DISABLED, USER_ACCESS_PERMIT_ENABLED, SUSPECTED_IMPOSTOR_PROFILE_DISABLED, UPDATED_FRIENDS_AD_DISABLED, PUNG_FRIEND_TAG_DISABLED, COLLECT_NETWORK_ERRORS, FRIEND_BY_PHONE_NUMBER_PROMOTION_DISABLED, CHATBUBBLE_VIEWABLE_IMPR_DISABLED, CHAT_TAB_BIZ_BOARD_DISABLED, ORIGINAL_QUALITY_DISABLED, KAKAO_UNIFIED_TERMS_DISABLED, SHARE_LOCATION_IN_KAKAOMAP_DISABLED, FRIEND_TAB_GIFT_ICON_ENABLED, SHORTFORM_TAB_DISABLED, KAKAO_STORY_FETCH_DISABLED, LANDING_PROFILE_FROM_COMMENT_DISABLED, LANDING_PROFILE_FROM_LIKE_DISABLED, CHATGPT_FOR_KAKAO_DISABLED, NORMAL_CHAT_ROOM_COMMENT_DISABLED, OPEN_CHAT_ROOM_COMMENT_DISABLED, SCRAP_BUBBLE_ONLY_DISABLED};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i, String str2, boolean z, String str3) {
            this.key = str2;
            this.defaultValue = z;
            this.versionString = str3;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final boolean getDefaultValue() {
            return this.defaultValue;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getVersionString() {
            return this.versionString;
        }
    }

    Object a(Continuation<? super Set<? extends b>> continuation);

    Object b(b bVar, Continuation<? super g<Boolean>> continuation);

    Object c(String str, Continuation<? super Unit> continuation);

    @Deprecated
    boolean d(b type);

    @Deprecated
    boolean e(b type);

    Object f(b bVar, Continuation<? super g<Boolean>> continuation);

    Object g(String str, Continuation<? super Unit> continuation);
}
