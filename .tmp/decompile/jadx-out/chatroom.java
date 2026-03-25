package com.kakao.talk.activity.chatroom;

import Dg.r;
import L00.b3;
import M00.b;
import Nl.C16038l1;
import Nl.N1;
import S2.Z0;
import Wp.C20899a;
import Xd.y;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.O;
import c50.C25148b;
import com.kakao.talk.activity.chatroom.ChatHolderFragment;
import com.kakao.talk.activity.chatroom.ChatRoomHolderActivity;
import com.kakao.talk.activity.chatroom.e;
import com.kakao.talk.activity.i;
import com.kakao.talk.application.migration.a;
import es.C29957y1;
import hp.C32397t;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.A;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mf.AbstractC36394c;
import mf.g4;
import mf.i4;
import tK.AbstractC42873e;
import tK.C42876h;

/* JADX INFO: compiled from: ChatRoomHolderActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\tB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u000bJ\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107R$\u0010>\u001a\u0004\u0018\u0001088\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010&¨\u0006Q"}, d2 = {"Lcom/kakao/talk/activity/chatroom/ChatRoomHolderActivity;", "Lcom/kakao/talk/activity/d;", "Lcom/kakao/talk/activity/chatroom/e;", "Lmf/g4;", "LXd/y;", "LDg/r;", "Lmf/i4;", "Lcom/kakao/talk/activity/i;", "Lcom/kakao/talk/application/migration/a;", "LM00/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "finish", "Landroid/view/KeyEvent;", "event", "", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "", "keyCode", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "onKeyDown", "Lcom/kakao/talk/activity/chatroom/ChatHolderFragment;", "F0", "()Lcom/kakao/talk/activity/chatroom/ChatHolderFragment;", "Lcom/kakao/talk/activity/chatroom/d;", "fragment", "L", "(Lcom/kakao/talk/activity/chatroom/d;)V", "h", "()Z", "color", "o2", "(I)Z", "", "amount", "K1", "(IF)Z", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "getStatusBarColor", "()I", "", "chatId", "K0", "(Ljava/lang/Long;)V", "LtK/e;", "LtK/e;", "l", "()LtK/e;", "Z4", "(LtK/e;)V", "keyboardWindowInsetsHelper", "Les/y1;", "M", "Lkotlin/Lazy;", "X4", "()Les/y1;", "binding", "N", "Lcom/kakao/talk/activity/chatroom/ChatHolderFragment;", "chatHolderFragment", "O", "Z", "isLocked", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "z0", "clearAllOnOpen", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ChatRoomHolderActivity extends com.kakao.talk.activity.d implements e, g4, y, r, i4, com.kakao.talk.activity.i, com.kakao.talk.application.migration.a, M00.b {

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    public AbstractC42873e keyboardWindowInsetsHelper;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    public final Lazy binding = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.NONE, new a(this));

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    public ChatHolderFragment chatHolderFragment;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    public boolean isLocked;

    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function0<C29957y1> {

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final /* synthetic */ AppCompatActivity f175118C;

        public a(AppCompatActivity appCompatActivity) {
            this.f175118C = appCompatActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C29957y1 invoke() {
            LayoutInflater layoutInflater = this.f175118C.getLayoutInflater();
            Intrinsics.i(layoutInflater, "getLayoutInflater(...)");
            return C29957y1.c(layoutInflater);
        }
    }

    public static final Unit Y4(View targetView, G2.b insets) {
        Intrinsics.j(targetView, "targetView");
        Intrinsics.j(insets, "insets");
        return Unit.f309540a;
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public d B3() throws IllegalArgumentException {
        return e.b.f(this);
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public ChatHolderFragment F0() {
        ChatHolderFragment chatHolderFragment = this.chatHolderFragment;
        if (chatHolderFragment == null || !chatHolderFragment.isAdded()) {
            return null;
        }
        return chatHolderFragment;
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public C16038l1 H2() {
        return e.b.c(this);
    }

    @Override // tK.InterfaceC42877i
    public AbstractC42873e J() {
        return r.a.c(this);
    }

    @Override // M00.b
    public void K0(Long chatId) {
        c cVarE3 = e3();
        if (cVarE3 != null) {
            cVarE3.xf(true);
            long id2 = cVarE3.N3().getId();
            if ((chatId != null && id2 == chatId.longValue()) || chatId == null) {
                cVarE3.finish();
            }
        }
    }

    @Override // mf.i4
    public boolean K1(int color, float amount) {
        int iF = C25148b.f(color, amount);
        View decorView = getWindow().getDecorView();
        Intrinsics.i(decorView, "getDecorView(...)");
        b3.a(decorView, iF);
        new Z0(getWindow(), getWindow().getDecorView()).d(C20899a.a(color));
        return false;
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public void L(d fragment) {
        Intrinsics.j(fragment, "fragment");
        super.finish();
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public d N1() {
        return e.b.b(this);
    }

    public boolean W4(Activity activity) {
        return a.C4524a.a(this, activity);
    }

    public final C29957y1 X4() {
        return (C29957y1) this.binding.getValue();
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public void Y2(ChatHolderFragment chatHolderFragment) {
        e.b.g(this, chatHolderFragment);
    }

    public void Z4(AbstractC42873e abstractC42873e) {
        this.keyboardWindowInsetsHelper = abstractC42873e;
    }

    @Override // Dg.r
    public ViewGroup a0() {
        return r.a.b(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        AbstractC36394c abstractC36394cP3;
        Intrinsics.j(event, "event");
        d dVarN1 = N1();
        if ((dVarN1 == null || (abstractC36394cP3 = dVarN1.P3()) == null) ? false : abstractC36394cP3.a(event)) {
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public c e3() {
        return e.b.a(this);
    }

    @Override // com.kakao.talk.activity.d, android.app.Activity
    public void finish() {
        super.finish();
        c cVarE3 = e3();
        if (cVarE3 != null) {
            cVarE3.finish();
        }
    }

    @Override // com.kakao.talk.activity.d
    public int getStatusBarColor() {
        c cVarE3 = e3();
        return cVarE3 != null ? cVarE3.ea() : super.getStatusBarColor();
    }

    @Override // mf.g4
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getIsLocked() {
        return this.isLocked;
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public boolean h0() {
        return e.b.d(this);
    }

    @Override // com.kakao.talk.activity.chatroom.e
    public boolean k0(ChatHolderFragment chatHolderFragment) {
        return e.b.e(this, chatHolderFragment);
    }

    @Override // tK.InterfaceC42877i
    /* JADX INFO: renamed from: l, reason: from getter */
    public AbstractC42873e getKeyboardWindowInsetsHelper() {
        return this.keyboardWindowInsetsHelper;
    }

    @Override // mf.i4
    public boolean o2(int color) {
        return setStatusBarColor(color);
    }

    @Override // com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        int i11 = 0;
        int i12 = 1;
        super.onCreate(savedInstanceState);
        if (W4(this)) {
            return;
        }
        C42876h c42876h = C42876h.f358375a;
        AbstractC42873e abstractC42873eB = c42876h.b(this);
        Z4(abstractC42873eB);
        FrameLayout root = X4().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        new Q00.b(root, A.j(new R00.a(i11, new Function2() { // from class: mf.P3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChatRoomHolderActivity.Y4((View) obj, (G2.b) obj2);
            }
        }, i12, null), new R00.b(abstractC42873eB)), false, 4, null).e("ChatRoomHolderActivity");
        FrameLayout root2 = X4().getRoot();
        Intrinsics.i(root2, "getRoot(...)");
        c42876h.d(root2, abstractC42873eB);
        FrameLayout root3 = X4().getRoot();
        Intrinsics.i(root3, "getRoot(...)");
        I4(root3, false);
        if (savedInstanceState != null) {
            Fragment fragmentP0 = getSupportFragmentManager().p0(X4().f281615b.getId());
            Intrinsics.h(fragmentP0, "null cannot be cast to non-null type com.kakao.talk.activity.chatroom.ChatHolderFragment");
            this.chatHolderFragment = (ChatHolderFragment) fragmentP0;
            return;
        }
        ChatHolderFragment.Companion companion = ChatHolderFragment.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        ChatHolderFragment chatHolderFragmentA = companion.a(intent);
        this.chatHolderFragment = chatHolderFragmentA;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.i(supportFragmentManager, "getSupportFragmentManager(...)");
        O oS2 = supportFragmentManager.s();
        oS2.u(X4().f281615b.getId(), chatHolderFragmentA);
        oS2.l();
    }

    @Override // com.kakao.talk.activity.d, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC42873e keyboardWindowInsetsHelper = getKeyboardWindowInsetsHelper();
        if (keyboardWindowInsetsHelper != null) {
            keyboardWindowInsetsHelper.h();
        }
    }

    @Override // com.kakao.talk.activity.d, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        AbstractC36394c abstractC36394cP3;
        Intrinsics.j(event, "event");
        d dVarN1 = N1();
        if ((dVarN1 == null || (abstractC36394cP3 = dVarN1.P3()) == null) ? false : abstractC36394cP3.b(keyCode, event)) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // com.kakao.talk.activity.d, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        AbstractC36394c abstractC36394cP3;
        Intrinsics.j(event, "event");
        d dVarN1 = N1();
        if ((dVarN1 == null || (abstractC36394cP3 = dVarN1.P3()) == null) ? false : abstractC36394cP3.c(keyCode, event)) {
            return true;
        }
        return super.onKeyUp(keyCode, event);
    }

    @Override // com.kakao.talk.activity.d, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        N1 n1V3;
        C32397t c32397tN3;
        c cVarE3;
        ChatHolderFragment chatHolderFragment;
        Intrinsics.j(intent, "intent");
        super.onNewIntent(intent);
        long longExtra = intent.getLongExtra("chatRoomId", 0L);
        if (longExtra > 0 && ((chatHolderFragment = this.chatHolderFragment) == null || longExtra != chatHolderFragment.T3())) {
            ChatHolderFragment chatHolderFragmentA = ChatHolderFragment.INSTANCE.a(intent);
            this.chatHolderFragment = chatHolderFragmentA;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.i(supportFragmentManager, "getSupportFragmentManager(...)");
            O oS2 = supportFragmentManager.s();
            oS2.u(X4().f281615b.getId(), chatHolderFragmentA);
            oS2.l();
        }
        if (intent.hasExtra("intent_key_join_thread_id")) {
            c cVarE32 = e3();
            if (cVarE32 != null) {
                cVarE32.qa(intent);
                return;
            }
            return;
        }
        if (intent.hasExtra("BUNDLE_KEY_THREAD_CHATLOG_ID")) {
            long longExtra2 = intent.getLongExtra("BUNDLE_KEY_CHAT_ROOM_ID", 0L);
            c cVarE33 = e3();
            if (cVarE33 == null || (c32397tN3 = cVarE33.N3()) == null || longExtra2 != c32397tN3.getId() || (cVarE3 = e3()) == null) {
                return;
            }
            cVarE3.Be(intent);
            return;
        }
        c cVarE34 = e3();
        if (cVarE34 != null) {
            cVarE34.s8();
        }
        ChatHolderFragment chatHolderFragmentF0 = F0();
        if (chatHolderFragmentF0 != null && (n1V3 = chatHolderFragmentF0.V3()) != null) {
            n1V3.z();
        }
        c cVarE35 = e3();
        if (cVarE35 != null) {
            cVarE35.Y2();
        }
    }

    @Override // com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.isLocked = A4();
    }

    @Override // com.kakao.talk.activity.i
    /* JADX INFO: renamed from: t3 */
    public i.a getThemeApplyType() {
        return i.a.ALL;
    }

    @Override // M00.b
    public void u0() {
        b.a.a(this);
    }

    @Override // tK.InterfaceC42877i
    public AbstractC42873e v0() {
        return r.a.a(this);
    }

    @Override // M00.b
    public void y3() {
        b.a.d(this);
    }

    @Override // M00.b
    public boolean z0() {
        return true;
    }
}
