package ys;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.kakao.talk.drawer.contract.dialog.ForwardType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import ry0.C2730t;

/* JADX INFO: compiled from: IDrawerDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH&¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lys/a;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType;", "forwardType", "", "referrer", "", "e", "(Landroidx/fragment/app/FragmentManager;Lcom/kakao/talk/drawer/contract/dialog/ForwardType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "chatId", "", "isEditable", "from", "d", "(Landroidx/fragment/app/FragmentManager;JZLjava/lang/String;)V", "a", "inviteLink", "b", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;ZLjava/lang/String;)V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "afterConfirm", "Lhp/t;", "chatRoom", "c", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lhp/t;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: ys.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IDrawerDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0514a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a aVar, Context context, Function0 function0, C2730t c2730t, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMediaExpireDialog");
            }
            if ((i & 1) != 0) {
                context = null;
            }
            if ((i & 2) != 0) {
                function0 = null;
            }
            if ((i & 4) != 0) {
                c2730t = null;
            }
            aVar.c(context, function0, c2730t);
        }
    }

    void a(FragmentManager fragmentManager, long chatId, boolean isEditable, String from);

    void b(FragmentManager fragmentManager, String inviteLink, boolean isEditable, String from);

    void c(Context context, Function0<Unit> afterConfirm, C2730t chatRoom);

    void d(FragmentManager fragmentManager, long chatId, boolean isEditable, String from);

    Object e(FragmentManager fragmentManager, ForwardType forwardType, String str, Continuation<? super Unit> continuation);
}
