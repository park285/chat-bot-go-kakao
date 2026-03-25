package ry0;

import Kp.b;
import com.kakao.tiara.data.Click;
import com.kakao.tiara.data.LogBuilder;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.AdvertisingId;
import ry0.C0814d;
import ry0.C0989d;
import t50.o;
import t50.p;

/* JADX INFO: renamed from: Ep.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommercePickerTiara.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0012J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0012R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001f"}, d2 = {"LEp/m;", "", "<init>", "()V", "LEp/m$a;", "page", "", "selectedCount", "", "h", "(LEp/m$a;I)V", "", "isOpenChat", "", "chatId", "d", "(LEp/m$a;ZJ)V", "l", "(LEp/m$a;)V", "k", "i", "g", "e", "j", "f", "Lt50/p;", "b", "Lkotlin/Lazy;", "()Lt50/p;", "tiaraTracker", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0631m {
    public static final C0631m a = new C0631m();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy tiaraTracker = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ep.l
        public final Object invoke() {
            return C0631m.c();
        }
    });
    public static final int c = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ep.m$a */
    /* JADX INFO: compiled from: CommercePickerTiara.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"LEp/m$a;", "", "", "page", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getPage", "()Ljava/lang/String;", "FRIEND_PICKER", "CHAT_ROOM_PICKER", "TAB_PICKER", "MEMBER_PICKER", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final String page;
        public static final a FRIEND_PICKER = new a("FRIEND_PICKER", 0, "friend_picker");
        public static final a CHAT_ROOM_PICKER = new a("CHAT_ROOM_PICKER", 1, "chatroom_picker");
        public static final a TAB_PICKER = new a("TAB_PICKER", 2, "tab_picker");
        public static final a MEMBER_PICKER = new a("MEMBER_PICKER", 3, "member_picker");

        private static final /* synthetic */ a[] $values() {
            return new a[]{FRIEND_PICKER, CHAT_ROOM_PICKER, TAB_PICKER, MEMBER_PICKER};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i, String str2) {
            this.page = str2;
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

        public final String getPage() {
            return this.page;
        }
    }

    public static final p c() {
        o.b bVar = new o.b();
        b bVar2 = b.a;
        AdvertisingId advertisingIdA = C0814d.a(bVar2);
        bVar.t(String.valueOf(C0989d.a(bVar2).l()));
        bVar.u(advertisingIdA.c(true));
        bVar.A(advertisingIdA.getLimitAdTrackingEnabled());
        bVar.w(1);
        return p.q("gift.kakao.com", bVar.x());
    }

    public final p b() {
        return (p) tiaraTracker.getValue();
    }

    public final void d(a page, boolean isOpenChat, long chatId) {
        Intrinsics.j(page, "page");
        LogBuilder logBuilderSection = b().F(page.getPage() + "확인 버튼").page(page.getPage()).section("picker");
        Map mapC = v.c();
        mapC.put("chat_type", isOpenChat ? "OPEN_CHAT" : "NORMAL");
        mapC.put("chat_id", String.valueOf(chatId));
        logBuilderSection.customProps(v.b(mapC)).click(new Click.Builder().layer1("btn_confirm").copy("확인 버튼").build()).track();
    }

    public final void e(a page) {
        Intrinsics.j(page, "page");
        b().F(page.getPage() + "채팅방선택").page(page.getPage()).section("picker").click(new Click.Builder().layer1("chat_list").layer2("chat_select").copy("채팅방선택").build()).track();
    }

    public final void f(a page) {
        Intrinsics.j(page, "page");
        b().F(page.getPage() + "탭바_채팅탭").page(page.getPage()).section("picker").click(new Click.Builder().layer1("tab").layer2("tab_chatroom").copy("탭바_채팅탭").build()).track();
    }

    public final void g(a page) {
        Intrinsics.j(page, "page");
        b().F(page.getPage() + "친구해제").page(page.getPage()).section("picker").click(new Click.Builder().layer1("friend_list").layer2("friends_delete").copy("친구해제").build()).track();
    }

    public final void h(a page, int selectedCount) {
        Intrinsics.j(page, "page");
        LogBuilder logBuilderSection = b().F(page.getPage() + "확인 버튼").page(page.getPage()).section("picker");
        Map mapC = v.c();
        mapC.put("receiver_count", String.valueOf(selectedCount));
        logBuilderSection.customProps(v.b(mapC)).click(new Click.Builder().layer1("btn_confirm").copy("확인 버튼").build()).track();
    }

    public final void i(a page) {
        Intrinsics.j(page, "page");
        b().F(page.getPage() + "친구선택").page(page.getPage()).section("picker").click(new Click.Builder().layer1("friend_list").layer2("friends_select").copy("친구선택").build()).track();
    }

    public final void j(a page) {
        Intrinsics.j(page, "page");
        b().F(page.getPage() + "탭바_친구탭").page(page.getPage()).section("picker").click(new Click.Builder().layer1("tab").layer2("tab_friends").copy("탭바_친구탭").build()).track();
    }

    public final void k(a page) {
        Intrinsics.j(page, "page");
        b().F(page.getPage() + "검색바").page(page.getPage()).section("picker").click(new Click.Builder().layer1("btn_search").copy("검색바").build()).track();
    }

    public final void l(a page) {
        Intrinsics.j(page, "page");
        b().F(page.getPage() + "친구 삭제").page(page.getPage()).section("picker").click(new Click.Builder().layer1("friend_delete").copy("친구 삭제").build()).track();
    }
}
