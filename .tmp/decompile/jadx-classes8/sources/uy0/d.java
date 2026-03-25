package uy0;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.kakao.talk.drawer.contract.dialog.ForwardType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;
import ys.a;

/* JADX INFO: compiled from: DummyDrawerDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001d\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"LAs/d;", "Lys/a;", "<init>", "()V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType;", "forwardType", "", "referrer", "", "e", "(Landroidx/fragment/app/FragmentManager;Lcom/kakao/talk/drawer/contract/dialog/ForwardType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "chatId", "", "isEditable", "from", "d", "(Landroidx/fragment/app/FragmentManager;JZLjava/lang/String;)V", "inviteLink", "b", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;ZLjava/lang/String;)V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "afterConfirm", "Lhp/t;", "chatRoom", "c", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lhp/t;)V", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements a {
    public static final d a = new d();

    @Override // ys.a
    public void a(FragmentManager fragmentManager, long chatId, boolean isEditable, String from) {
        Intrinsics.j(fragmentManager, "fragmentManager");
        Intrinsics.j(from, "from");
    }

    @Override // ys.a
    public void b(FragmentManager fragmentManager, String inviteLink, boolean isEditable, String from) {
        Intrinsics.j(fragmentManager, "fragmentManager");
        Intrinsics.j(inviteLink, "inviteLink");
        Intrinsics.j(from, "from");
    }

    @Override // ys.a
    public void d(FragmentManager fragmentManager, long chatId, boolean isEditable, String from) {
        Intrinsics.j(fragmentManager, "fragmentManager");
        Intrinsics.j(from, "from");
    }

    @Override // ys.a
    public Object e(FragmentManager fragmentManager, ForwardType forwardType, String str, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // ys.a
    public void c(Context context, Function0<Unit> afterConfirm, C2730t chatRoom) {
    }
}
