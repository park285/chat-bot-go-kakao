package ry0;

import android.net.Uri;
import androidx.lifecycle.i0;
import com.kakao.talk.activity.friend.picker.model.PickerTitle;
import com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerParams;
import com.kakao.talk.commerce.ui.picker.friend.CommerceFriendPickerParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oi.g;
import ry0.C0623f;
import ry0.InterfaceC3038a;
import ty0.a;
import uy0.B;
import uy0.G;
import uy0.I;
import uy0.i;

/* JADX INFO: renamed from: pp.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseCommerceViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\u0004J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0004J\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u00020\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0005¢\u0006\u0004\b&\u0010\u0004J\r\u0010'\u001a\u00020\r¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b)\u0010!J-\u0010.\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\t2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J9\u00105\u001a\u00020\u00052\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u00010\r2\u0006\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u00106J)\u00109\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00108\u001a\u0002072\b\u00100\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b9\u0010:J)\u0010>\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010\r2\b\u0010=\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0018¢\u0006\u0004\b@\u0010AR\"\u0010G\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\fR\"\u0010K\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010\fR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020M0Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lpp/c;", "Landroidx/lifecycle/i0;", "", "<init>", "()V", "", "m2", "u2", "t2", "", "shouldVisible", "p2", "(Z)V", "", "schemeId", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "params", "r2", "(Ljava/lang/String;Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;)V", "Loi/g;", "selectedTab", "Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "title", "focus", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "friendPickerParams", "chatRoomPickerParams", "s2", "(Ljava/lang/String;Loi/g;Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;ZLcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;)V", "k2", "(Ljava/lang/String;)V", "url", "j2", "(Ljava/lang/String;)Z", "", "host", "b2", "(Ljava/util/List;)V", "c2", "e2", "()Ljava/lang/String;", "i2", "downloadUrl", "showToast", "Lpp/a$c$a;", "type", "l2", "(Ljava/lang/String;Ljava/lang/String;ZLpp/a$c$a;)V", "videoUrl", "returnUrl", "closeWebView", "openUrl", "isMute", "x2", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "", "startSec", "o2", "(Ljava/lang/String;JLjava/lang/String;)V", "stickerImage", "topColor", "bottomColor", "q2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "n2", "(Ljava/lang/String;Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;)V", "C", "Z", "d2", "()Z", "v2", "forceClearHistoryWhenOnPageFinished", "D", "g2", "w2", "shouldShowOverlayPermissionAlert", "Luy0/B;", "Lpp/a;", "E", "Luy0/B;", "_viewEvent", "Luy0/G;", "F", "Luy0/G;", "h2", "()Luy0/G;", "viewEvent", "", "G", "Ljava/util/List;", "noNativeHeaderHosts", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3040c extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean forceClearHistoryWhenOnPageFinished;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean shouldShowOverlayPermissionAlert = true;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final B<InterfaceC3038a> _viewEvent;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final G<InterfaceC3038a> viewEvent;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final List<String> noNativeHeaderHosts;

    public C3040c() {
        B<InterfaceC3038a> b = I.b(0, 1, (a) null, 5, (Object) null);
        this._viewEvent = b;
        this.viewEvent = i.c(b);
        this.noNativeHeaderHosts = new ArrayList();
    }

    public static final CharSequence f2(String str) {
        Intrinsics.j(str, "it");
        return "\"" + str + "\"";
    }

    public final void b2(List<String> host) {
        Intrinsics.j(host, "host");
        this.noNativeHeaderHosts.addAll(host);
    }

    public final void c2() {
        this.noNativeHeaderHosts.clear();
    }

    /* JADX INFO: renamed from: d2, reason: from getter */
    public final boolean getForceClearHistoryWhenOnPageFinished() {
        return this.forceClearHistoryWhenOnPageFinished;
    }

    public final String e2() {
        return CollectionsKt.joinToString$default(this.noNativeHeaderHosts, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: pp.b
            public final Object invoke(Object obj) {
                return C3040c.f2((String) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: renamed from: g2, reason: from getter */
    public final boolean getShouldShowOverlayPermissionAlert() {
        return this.shouldShowOverlayPermissionAlert;
    }

    public final G<InterfaceC3038a> h2() {
        return this.viewEvent;
    }

    public final boolean i2(String host) {
        if (host != null) {
            return this.noNativeHeaderHosts.contains(host);
        }
        return false;
    }

    public final boolean j2(String url) {
        if (url == null) {
            return false;
        }
        if (!C0623f.a.g(Uri.parse(url))) {
            return false;
        }
        this._viewEvent.d(new InterfaceC3038a.LoadCommerceAuthUrl(url));
        return true;
    }

    public final void k2(String schemeId) {
        Intrinsics.j(schemeId, "schemeId");
        this._viewEvent.d(new InterfaceC3038a.CallBackNoNativeHeaderHost(schemeId));
    }

    public final void l2(String schemeId, String downloadUrl, boolean showToast, InterfaceC3038a.DownloadMedia.EnumC0459a type) {
        Intrinsics.j(schemeId, "schemeId");
        Intrinsics.j(downloadUrl, "downloadUrl");
        Intrinsics.j(type, "type");
        if (downloadUrl.length() == 0) {
            return;
        }
        this._viewEvent.d(new InterfaceC3038a.DownloadMedia(schemeId, downloadUrl, showToast, type));
    }

    public final void m2() {
        this._viewEvent.d(InterfaceC3038a.d.a);
    }

    public final void n2(String schemeId, CommerceFriendPickerParams params) {
        Intrinsics.j(schemeId, "schemeId");
        Intrinsics.j(params, "params");
        this._viewEvent.d(new InterfaceC3038a.FriendPicker(schemeId, params));
    }

    public void o2(String schemeId, long startSec, String videoUrl) {
        Intrinsics.j(schemeId, "schemeId");
        this._viewEvent.d(new InterfaceC3038a.CallPipClose(schemeId, startSec, videoUrl));
    }

    public final void p2(boolean shouldVisible) {
        this._viewEvent.d(new InterfaceC3038a.SetWebViewAsVisible(shouldVisible));
    }

    public final void q2(String stickerImage, String topColor, String bottomColor) {
        Intrinsics.j(stickerImage, "stickerImage");
        if (stickerImage.length() == 0) {
            return;
        }
        this._viewEvent.d(new InterfaceC3038a.InstagramShare(stickerImage, topColor, bottomColor));
    }

    public final void r2(String schemeId, CommerceChatRoomPickerParams params) {
        Intrinsics.j(schemeId, "schemeId");
        Intrinsics.j(params, "params");
        this._viewEvent.d(new InterfaceC3038a.StartCommerceChatRoomPicker(schemeId, params));
    }

    public final void s2(String schemeId, g selectedTab, PickerTitle title, boolean focus, CommerceFriendPickerParams friendPickerParams, CommerceChatRoomPickerParams chatRoomPickerParams) {
        Intrinsics.j(schemeId, "schemeId");
        Intrinsics.j(selectedTab, "selectedTab");
        Intrinsics.j(friendPickerParams, "friendPickerParams");
        Intrinsics.j(chatRoomPickerParams, "chatRoomPickerParams");
        this._viewEvent.d(new InterfaceC3038a.StartCommerceTabPicker(schemeId, selectedTab, title, focus, friendPickerParams, chatRoomPickerParams));
    }

    public final void t2() {
        this._viewEvent.d(InterfaceC3038a.l.a);
    }

    public final void u2() {
        this._viewEvent.d(InterfaceC3038a.m.a);
    }

    public final void v2(boolean z) {
        this.forceClearHistoryWhenOnPageFinished = z;
    }

    public final void w2(boolean z) {
        this.shouldShowOverlayPermissionAlert = z;
    }

    public void x2(String videoUrl, String returnUrl, boolean closeWebView, String openUrl, boolean isMute) {
        Intrinsics.j(videoUrl, "videoUrl");
        Intrinsics.j(returnUrl, "returnUrl");
        this._viewEvent.d(new InterfaceC3038a.Pip(videoUrl, returnUrl, closeWebView, openUrl, isMute));
    }
}
