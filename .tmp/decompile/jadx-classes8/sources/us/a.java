package us;

import Au.n;
import androidx.paging.h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IDrawerAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lus/a;", "", "Landroidx/paging/h0;", "LAu/n;", "pagingData", "", "l", "(Landroidx/paging/h0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "position", "i", "(I)LAu/n;", "notifyItemChanged", "(I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    n i(int position);

    Object l(h0<n> h0Var, Continuation<? super Unit> continuation);

    void notifyItemChanged(int position);
}
