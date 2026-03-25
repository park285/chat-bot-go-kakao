package uy0;

import Z40.a;
import Z40.b;
import c3.h;
import h3.f;
import h3.i;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import r50.d;

/* JADX INFO: renamed from: Tq.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DebugPreferences.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bF\n\u0002\u0010\t\n\u0002\b:\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00158F¢\u0006\u0006\u001a\u0004\b!\u0010\u0018R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b#\u0010\u0018R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b&\u0010\u0018R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b(\u0010\u0018R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b*\u0010\u0018R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b,\u0010\u0018R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b.\u0010\u0018R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b0\u0010\u0018R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8F¢\u0006\u0006\u001a\u0004\b2\u0010\u001cR\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b4\u0010\u0018R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b6\u0010\u0018R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b8\u0010\u0018R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b:\u0010\u0018R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b<\u0010\u0018R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020%0\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0018R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b@\u0010\u0018R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bB\u0010\u0018R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bD\u0010\u0018R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bF\u0010\u0018R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bH\u0010\u0018R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0018R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bL\u0010\u0018R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020 0\u00158F¢\u0006\u0006\u001a\u0004\bN\u0010\u0018R\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bP\u0010\u0018R\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bR\u0010\u0018R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bT\u0010\u0018R\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bV\u0010\u0018R\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bX\u0010\u0018R\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\bZ\u0010\u0018R\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b\\\u0010\u0018R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b^\u0010\u0018R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b`\u0010\u0018R\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bb\u0010\u0018R\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bd\u0010\u0018R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bf\u0010\u0018R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bh\u0010\u0018R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020 0\u00158F¢\u0006\u0006\u001a\u0004\bj\u0010\u0018R\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020l0\u001a8F¢\u0006\u0006\u001a\u0004\bm\u0010\u001cR\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020 0\u001a8F¢\u0006\u0006\u001a\u0004\bo\u0010\u001cR\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020%0\u001a8F¢\u0006\u0006\u001a\u0004\bq\u0010\u001cR\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020 0\u001a8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u001cR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020 0\u00158F¢\u0006\u0006\u001a\u0004\bt\u0010\u0018R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020 0\u00158F¢\u0006\u0006\u001a\u0004\bv\u0010\u0018R\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bx\u0010\u0018R\u0017\u0010{\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\bz\u0010\u0018R\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b|\u0010\u0018R\u0017\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0006\u001a\u0004\b~\u0010\u0018R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u0018R\u0019\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u00158F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u0018R\u0019\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0018R\u0019\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0018R\u0019\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0018R\u0019\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0018R\u0019\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0018R\u0019\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u0018R\u0019\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u0018R\u0019\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u0018R\u0019\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u0018R\u0019\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u00158F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010\u0018R\u0019\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010\u0018R\u0019\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00158F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u0018R\u0019\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010\u001cR\u0019\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8F¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010\u001cR\u0019\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0007\u001a\u0005\b \u0001\u0010\u0018R\u0019\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010\u0018R\u0019\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010\u0018¨\u0006¦\u0001"}, d2 = {"LTq/d;", "", "<init>", "()V", "Lr50/d;", "b", "Lr50/d;", "getDataStorable", "()Lr50/d;", "dataStorable", "LTq/a;", "c", "Lkotlin/Lazy;", "getChatLogContextMenu", "()LTq/a;", "chatLogContextMenu", "Lc3/h;", "Lh3/f;", "k", "()Lc3/h;", "dataStore", "LZ40/a;", "", "w", "()LZ40/a;", "kakaoSearchCustomHost", "LZ40/b;", "N", "()LZ40/b;", "talkTipWebViewHost", "d", "bookingWebViewHost", "", "y", "moreTabAdServerType", "r", "gameChipUrl", "", "Y", "isEmoticonFavoriteToastEnabled", "Z", "isEmoticonPlusItemIconEnabled", "V", "isCheckFavoriteEmoticonSpushDeviceId", "x", "katalkServerHost", "f", "channelServerHostRocket", "B", "pilsnerHost", "C", "pilsnerVariantHeader", "h0", "isProfileStickerGuidelineEnabled", "i0", "isReportLogEnabled", "P", "useCustomVersion", "j", "customUserAgent", "T", "isChatSendingNotCopyVideo", "t", "ignoreServerFeatureFlag", "c0", "isIntickerClickCountTestEnabled", "e0", "isIntickerRewardAnimationTestEnabled", "d0", "isIntickerRewardAnimationShowAlways", "F", "popupWindowMaxCount", "G", "popupWindowMaxCount1", "H", "popupWindowMaxCount2", "I", "popupWindowMaxCount3", "v", "intickerFriendsLevel", "s0", "isVoxSoundOffEnabled", "S", "isCecallTestToolEnabled", "W", "isCustomFriendUpdateIntervalModeEnabled", "a0", "isForceMemorialFriendManageEnabled", "t0", "isWarehouseAutoLoadingEnabled", "n", "eventDecorationData", "f0", "isMediaEmptyMode", "b0", "isGoogleMapMode", "q0", "isShowWarehouseInfoSkipToast", "s", "ignoreProfileUpdatedPush", "U", "isChatbubbleSubDevice", "R", "isAgreementViewMessageInSubDevice", "u", "includeLocoConnectState", "z", "networkConnectPendingTime", "", "p", "friendUpdateInterval", "L", "splitMode", "e", "canUseDevClientId", "adCount", "q", "friendsListAdServerType", "i", "chatsAdServerType", "Q", "useIssueDayBannerMock", "X", "isDdayMaxCountToThreeDigit", "O", "useChatMarkdownDebugMode", "r0", "isSkipProfileInvalidKeywordValidation", "m", "enableGptInChatTab", "M", "spoilerBlurAnimationTime", "l", "emoticonPreviewAutoplay", "l0", "isShowInfluencerBadge", "m0", "isShowMeBadge", "n0", "isShowMemorialProfile", "k0", "isShowFakeSignal", "o0", "isShowSuspendedUser", "j0", "isShowDeactivatedUser", "p0", "isShowUpdateNoticeBannerAlways", "g0", "isMemorialHasLastMessage", "A", "openChatTabAdServerType", "J", "shortFormDebugPlayerEnabled", "E", "playWithExoplayer", "o", "friendFeedTrendShortFormUiType", "K", "shortFormTabInitialContentId", "h", "chatgptMainHost", "g", "chatgptHalfViewHost", "D", "playMcpLoginHost", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1062d {
    public static final C1062d a = new C1062d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final d dataStorable = null;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy chatLogContextMenu = LazyKt__LazyJVMKt.b(new Function0() { // from class: Tq.c
        public final Object invoke() {
            return C1062d.b();
        }
    });
    public static final int d = 8;

    public static final C1059a b() {
        return new C1059a(a.k());
    }

    public final a<Integer> A() {
        return C1060b.c(k(), i.e("open_chat_tab_ad_server_type"), 0);
    }

    public final a<String> B() {
        return C1060b.f(k(), i.g("pilsner_host"), "");
    }

    public final b<String> C() {
        return C1060b.g(k(), i.g("pilsner_variant_header"));
    }

    public final a<String> D() {
        return C1060b.f(k(), i.g("playmcp_login_host"), "https://musinsa.com/");
    }

    public final a<Boolean> E() {
        return C1060b.a(k(), i.a("play_with_exoplayer"), false);
    }

    public final a<Boolean> F() {
        return C1060b.a(k(), i.a("popup_window_max_count"), false);
    }

    public final a<Boolean> G() {
        return C1060b.a(k(), i.a("popup_window_max_count_1"), false);
    }

    public final a<Boolean> H() {
        return C1060b.a(k(), i.a("popup_window_max_count_2"), false);
    }

    public final a<Boolean> I() {
        return C1060b.a(k(), i.a("popup_window_max_count_3"), false);
    }

    public final a<Boolean> J() {
        return C1060b.a(k(), i.a("debug_player_enabled"), false);
    }

    public final b<String> K() {
        return C1060b.g(k(), i.g("tab_initial_content_id"));
    }

    public final b<Integer> L() {
        return C1060b.d(k(), i.e("split_mode"));
    }

    public final a<Integer> M() {
        return C1060b.c(k(), i.e("spoiler_blur_animation_time"), 500);
    }

    public final b<String> N() {
        return C1060b.g(k(), i.g("talk_tip_web_view_host"));
    }

    public final a<Boolean> O() {
        return C1060b.a(k(), i.a("use_chat_markdown_debug_mode"), false);
    }

    public final a<Boolean> P() {
        return C1060b.a(k(), i.a("use_custom_version"), false);
    }

    public final a<Boolean> Q() {
        return C1060b.a(k(), i.a("use_issue_day_banner_mock"), false);
    }

    public final a<Boolean> R() {
        return C1060b.a(k(), i.a("is_agreement_view_message_in_sub_device"), true);
    }

    public final a<Boolean> S() {
        return C1060b.a(k(), i.a("is_cecall_test_tool_enabled"), false);
    }

    public final a<Boolean> T() {
        return C1060b.a(k(), i.a("is_chat_sending_not_copy_video"), false);
    }

    public final a<Boolean> U() {
        return C1060b.a(k(), i.a("is_chatbubble_sub_device"), false);
    }

    public final a<Boolean> V() {
        return C1060b.a(k(), i.a("is_check_favorite_emoticon_spush_device_id"), true);
    }

    public final a<Boolean> W() {
        return C1060b.a(k(), i.a("is_custom_friend_update_interval_mode_enabled"), false);
    }

    public final a<Boolean> X() {
        return C1060b.a(k(), i.a("is_dday_max_count_to_three_digit"), false);
    }

    public final a<Boolean> Y() {
        return C1060b.a(k(), i.a("is_emoticon_favorite_toast_enabled"), false);
    }

    public final a<Boolean> Z() {
        return C1060b.a(k(), i.a("is_emoticon_plus_item_icon_enabled"), false);
    }

    public final a<Boolean> a0() {
        return C1060b.a(k(), i.a("is_force_memorial_friend_manage_enabled"), false);
    }

    public final a<Boolean> b0() {
        return C1060b.a(k(), i.a("is_google_map_mode"), false);
    }

    public final b<Integer> c() {
        return C1060b.d(k(), i.e("ad_count"));
    }

    public final a<Boolean> c0() {
        return C1060b.a(k(), i.a("is_inticker_click_count_test_enabled"), false);
    }

    public final b<String> d() {
        return C1060b.g(k(), i.g("booking_web_view_host"));
    }

    public final a<Boolean> d0() {
        return C1060b.a(k(), i.a("is_inticker_reward_animation_show_always"), false);
    }

    public final b<Boolean> e() {
        return C1060b.b(k(), i.a("can_use_dev_client_id"));
    }

    public final a<Boolean> e0() {
        return C1060b.a(k(), i.a("is_inticker_reward_animation_test_enabled"), false);
    }

    public final a<String> f() {
        return C1060b.f(k(), i.g("channel_server_host_rocket"), "");
    }

    public final a<Boolean> f0() {
        return C1060b.a(k(), i.a("is_media_empty_mode"), false);
    }

    public final a<String> g() {
        return C1060b.f(k(), i.g("chatgpt_halfview_host"), "https://sandbox-booking.kakao.com/");
    }

    public final a<Boolean> g0() {
        return C1060b.a(k(), i.a("is_memorial_has_last_message"), false);
    }

    public final a<String> h() {
        return C1060b.f(k(), i.g("chatgpt_main_host"), "komi_host");
    }

    public final a<Boolean> h0() {
        return C1060b.a(k(), i.a("is_profile_sticker_guideline_enabled"), false);
    }

    public final a<Integer> i() {
        return C1060b.c(k(), i.e("chats_ad_server_type"), 0);
    }

    public final a<Boolean> i0() {
        return C1060b.a(k(), i.a("is_report_log_enabled"), false);
    }

    public final a<String> j() {
        return C1060b.f(k(), i.g("custom_user_agent"), "");
    }

    public final a<Boolean> j0() {
        return C1060b.a(k(), i.a("is_show_deactivated_user"), false);
    }

    public final h<f> k() {
        d dVar = dataStorable;
        if (dVar != null) {
            return dVar.getDataStore();
        }
        return null;
    }

    public final a<Boolean> k0() {
        return C1060b.a(k(), i.a("is_show_fake_signal"), false);
    }

    public final a<Boolean> l() {
        return C1060b.a(k(), i.a("emoticon_preview_auto_play"), false);
    }

    public final a<Boolean> l0() {
        return C1060b.a(k(), i.a("is_show_influencer_badge"), false);
    }

    public final a<Boolean> m() {
        return C1060b.a(k(), i.a("enable_gpt_in_chat_tab"), false);
    }

    public final a<Boolean> m0() {
        return C1060b.a(k(), i.a("is_show_me_badge"), false);
    }

    public final a<String> n() {
        return C1060b.f(k(), i.g("event_decoration_data"), "");
    }

    public final a<Boolean> n0() {
        return C1060b.a(k(), i.a("is_show_memorial_profile_badge"), false);
    }

    public final b<String> o() {
        return C1060b.g(k(), i.g("friend_feed_trend_short_form_ui_type"));
    }

    public final a<Boolean> o0() {
        return C1060b.a(k(), i.a("is_show_suspended_user"), false);
    }

    public final b<Long> p() {
        return C1060b.e(k(), i.f("friend_update_interval"));
    }

    public final a<Boolean> p0() {
        return C1060b.a(k(), i.a("is_show_update_notice_banner_always"), false);
    }

    public final a<Integer> q() {
        return C1060b.c(k(), i.e("friends_ad_server_type"), 0);
    }

    public final a<Boolean> q0() {
        return C1060b.a(k(), i.a("is_show_warehouse_info_skip_toast"), false);
    }

    public final a<String> r() {
        return C1060b.f(k(), i.g("game_chip_url"), "");
    }

    public final a<Boolean> r0() {
        return C1060b.a(k(), i.a("is_skip_profile_invalid_keyword_validation"), false);
    }

    public final a<Boolean> s() {
        return C1060b.a(k(), i.a("ignore_profile_updated_push"), false);
    }

    public final a<Boolean> s0() {
        return C1060b.a(k(), i.a("is_vox_sound_off_enabled"), false);
    }

    public final a<Boolean> t() {
        return C1060b.a(k(), i.a("ignore_server_feature_flag_ignore"), false);
    }

    public final a<Boolean> t0() {
        return C1060b.a(k(), i.a("is_warehouse_auto_loading_enabled"), true);
    }

    public final a<Boolean> u() {
        return C1060b.a(k(), i.a("include_loco_connect_state"), false);
    }

    public final a<Integer> v() {
        return C1060b.c(k(), i.e("inticker_friends_level"), 0);
    }

    public final a<String> w() {
        return C1060b.f(k(), i.g("kakao_search_custom_host"), "N/A");
    }

    public final a<String> x() {
        return C1060b.f(k(), i.g("katalk_server_host"), "");
    }

    public final a<Integer> y() {
        return C1060b.c(k(), i.e("more_tab_ad_server_type"), 0);
    }

    public final a<Integer> z() {
        return C1060b.c(k(), i.e("network_connect_pending_time"), 1000);
    }
}
