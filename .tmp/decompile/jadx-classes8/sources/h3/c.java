package h3;

import Kp.d;
import android.content.Context;
import androidx.datastore.core.CorruptionException;
import c3.h;
import com.kakao.talk.core.exception.NonCrashLogException;
import d3.b;
import h3.c;
import h3.f;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import r50.m;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.M;

/* JADX INFO: compiled from: CbtPreferences.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\nR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b!\u0010\u000fR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000fR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b%\u0010\u000fR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\f8F¢\u0006\u0006\u001a\u0004\b'\u0010\u000fR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b)\u0010\u000fR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b+\u0010\u000fR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b-\u0010\u000fR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b/\u0010\u000fR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b1\u0010\u000fR\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b3\u0010\u000fR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b5\u0010\u000fR\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b7\u0010\u000fR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b9\u0010\u000fR\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020;0\f8F¢\u0006\u0006\u001a\u0004\b<\u0010\u000fR\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020;0\f8F¢\u0006\u0006\u001a\u0004\b>\u0010\u000fR\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b@\u0010\u000fR\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bB\u0010\u000fR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bD\u0010\u000fR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bF\u0010\u000fR\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bH\u0010\u000fR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bJ\u0010\u000fR\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bL\u0010\u000fR\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bN\u0010\u000fR\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bP\u0010\u000fR\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\bR\u0010\u000f¨\u0006T"}, d2 = {"LSq/c;", "", "<init>", "()V", "Lr50/d;", "b", "Lr50/d;", "dataStorable", "Lc3/h;", "Lh3/f;", "()Lc3/h;", "dataStore", "LZ40/a;", "", "w", "()LZ40/a;", "isDefaultExternalBrowser", "LZ40/b;", "", "j", "()LZ40/b;", "thirdTab", "k", "useAdvancedKeywordNotification", "A", "isFadeTransitionEnabled", "t", "isChannelChatGroupingEnabled", "z", "isEnabledScalableGifWebp", "", "a", "actionByChatLogDrag", "y", "isEnableSendBigText", "p", "isAutoDownloadAlertNeeded", "C", "isInappExternalUrlForced", "e", "inappExternalUrl", "D", "isPlayYoutubePlayerInChatRoom", "l", "useDragChatRoomRead", "c", "excludesUnreadCountOfDisabledPushAlertChatRooms", "v", "isChatWidgetEnabled", "G", "isWearOpenChatNotificationOff", "h", "reactionMentionFlag", "B", "isFontSizeGestureEnabled", "E", "isRecordingPauseResumeEnabled", "u", "isChatBubbleMarkdownEnabled", "", "g", "inhouseNoticeRevisionOld", "f", "inhouseNoticeRevisionNew", "m", "usePungHistoryMonthView", "F", "isVideoViewHolderCaptureEnabled", "o", "isAdvancedCecallRingtoneEnabled", "x", "isDrawOnCecallScreenShareEnabled", "s", "isCecallHistoryRecordingProfileClickEnabled", "r", "isCecallHistoryChatRoomSearchEnabled", "q", "isCecallDenyMessageEnabled", "n", "useRemoteCrypto", "d", "filterChatThreadEntryScreenList", "i", "showChatFolderOnSharePicker", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final d dataStorable;
    public static final int c;

    /* JADX INFO: compiled from: CbtPreferences.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bR%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\t*\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Sq/c$a", "Lr50/d;", "Landroid/content/Context;", "context", "", "Lf3/a;", "Lh3/f;", "e", "(Landroid/content/Context;)Ljava/util/List;", "Lc3/h;", "C", "Lkotlin/properties/ReadOnlyProperty;", "d", "(Landroid/content/Context;)Lc3/h;", "dataStore", "getDataStore", "()Lc3/h;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements d {
        public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(a.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final ReadOnlyProperty dataStore = d.b.P(this, "Cbt_DataStore.pref", defaultPreferencesCorruptionHandler(new Function1() { // from class: Sq.b
            public final Object invoke(Object obj) {
                return c.a.c((CorruptionException) obj);
            }
        }), new C0157a(this), (M) null, 8, (Object) null);

        /* JADX INFO: renamed from: Sq.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CbtPreferences.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0157a extends FunctionReferenceImpl implements Function1<Context, List<? extends f3.a<f>>> {
            public C0157a(Object obj) {
                super(1, obj, a.class, "sharedPreferencesMigration", "sharedPreferencesMigration(Landroid/content/Context;)Ljava/util/List;", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<f3.a<f>> invoke(Context context) {
                Intrinsics.j(context, "p0");
                return ((a) ((CallableReference) this).receiver).e(context);
            }
        }

        public static final Unit c(CorruptionException corruptionException) {
            Intrinsics.j(corruptionException, "it");
            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("Cbt_DataStore.pref has corrupted and then produce emptyPreferences.", corruptionException), null, 2, null);
            return Unit.a;
        }

        public final h<f> d(Context context) {
            return (h) this.dataStore.getValue(context, D[0]);
        }

        public b<f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
            return d.b.r(this, function1);
        }

        public final List<f3.a<f>> e(Context context) {
            return i.listOf(g3.i.b(context, "Cbt.pref", (Set) null, 4, (Object) null));
        }

        public h<f> getDataStore() {
            h<f> hVarD = d(Kp.c.b(Kp.b.a));
            m.a(d.D5, "Cbt_DataStore.pref", hVarD);
            return hVarD;
        }

        public ReadOnlyProperty<Context, h<f>> preferencesDataStorable(String str, b<f> bVar, Function1<? super Context, ? extends List<? extends c3.f<f>>> function1, M m) {
            return d.b.O(this, str, bVar, function1, m);
        }
    }

    static {
        dataStorable = Kp.d.INSTANCE.a() == Kp.d.Cbt ? new a() : null;
        c = 8;
    }

    public final Z40.a<Boolean> A() {
        return h3.a.b(b(), i.a("using_fade_transition"), false);
    }

    public final Z40.a<Boolean> B() {
        return h3.a.b(b(), i.a("is_font_size_gesture_enabled"), false);
    }

    public final Z40.a<Boolean> C() {
        return h3.a.b(b(), i.a("inappExternalUrlForce"), false);
    }

    public final Z40.a<Boolean> D() {
        return h3.a.b(b(), i.a("youtubePlayerInChatRoom"), false);
    }

    public final Z40.a<Boolean> E() {
        return h3.a.b(b(), i.a("is_enable_recording_pause_resume_enabled"), false);
    }

    public final Z40.a<Boolean> F() {
        return h3.a.b(b(), i.a("is_video_view_holder_capture_enabled"), false);
    }

    public final Z40.a<Boolean> G() {
        return h3.a.b(b(), i.a("is_wearos_openchat_notification_off"), false);
    }

    public final Z40.a<Integer> a() {
        return h3.a.c(b(), i.e("action_by_drag"), 0);
    }

    public final h<f> b() {
        d dVar = dataStorable;
        if (dVar != null) {
            return dVar.getDataStore();
        }
        return null;
    }

    public final Z40.a<Boolean> c() {
        return h3.a.b(b(), i.a("excludes_unread_count_of_disabled_push_alert_chat_rooms"), false);
    }

    public final Z40.a<Boolean> d() {
        return h3.a.b(b(), i.a("filter_chat_thread_entry_screen_list"), false);
    }

    public final Z40.a<String> e() {
        return h3.a.e(b(), i.g("inappExternalUrl"), "");
    }

    public final Z40.a<Long> f() {
        return h3.a.d(b(), i.f("inhouse_notice_revision_old"), 0L);
    }

    public final Z40.a<Long> g() {
        return h3.a.d(b(), i.f("inhouse_notice_revision_new"), 0L);
    }

    public final Z40.a<Boolean> h() {
        return h3.a.b(b(), i.a("reaction_mention_flag"), false);
    }

    public final Z40.a<Boolean> i() {
        return h3.a.b(b(), i.a("show_chat_folder_on_share_picker"), false);
    }

    public final Z40.b<String> j() {
        return h3.a.f(b(), i.g("third_tab;"));
    }

    public final Z40.a<Boolean> k() {
        return h3.a.b(b(), i.a("use_advanced_keyword_notification"), false);
    }

    public final Z40.a<Boolean> l() {
        return h3.a.b(b(), i.a("use_drag_chatroom_read"), false);
    }

    public final Z40.a<Boolean> m() {
        return h3.a.b(b(), i.a("use_pung_history_month_view"), false);
    }

    public final Z40.a<Boolean> n() {
        h<f> hVarB = b();
        f.a aVarA = i.a("use_remote_crypto");
        d.Companion companion = Kp.d.INSTANCE;
        return h3.a.b(hVarB, aVarA, companion.a() == Kp.d.Cbt || companion.a() == Kp.d.Sandbox);
    }

    public final Z40.a<Boolean> o() {
        return h3.a.b(b(), i.a("is_advanced_cecall_ringtone_enabled"), false);
    }

    public final Z40.a<Boolean> p() {
        return h3.a.b(b(), i.a("media_view_auto_download_alert_needed"), false);
    }

    public final Z40.a<Boolean> q() {
        return h3.a.b(b(), i.a("is_cecall_deny_message_enabled"), false);
    }

    public final Z40.a<Boolean> r() {
        return h3.a.b(b(), i.a("is_cecall_history_chat_room_search_enabled"), false);
    }

    public final Z40.a<Boolean> s() {
        return h3.a.b(b(), i.a("is_cecall_history_recording_profile_click_enabled"), false);
    }

    public final Z40.a<Boolean> t() {
        return h3.a.b(b(), i.a("plus_chats_list"), false);
    }

    public final Z40.a<Boolean> u() {
        return h3.a.b(b(), i.a("is_chat_bubble_markdown_enabled"), false);
    }

    public final Z40.a<Boolean> v() {
        return h3.a.b(b(), i.a("is_chat_widget_enabled"), false);
    }

    public final Z40.a<Boolean> w() {
        return h3.a.b(b(), i.a("defaultExternalBrowser"), false);
    }

    public final Z40.a<Boolean> x() {
        return h3.a.b(b(), i.a("is_draw_on_screen_share_enabled"), false);
    }

    public final Z40.a<Boolean> y() {
        return h3.a.b(b(), i.a("enable_send_big_text"), false);
    }

    public final Z40.a<Boolean> z() {
        return h3.a.b(b(), i.a("is_enabled_scalable_gif_webp"), false);
    }
}
