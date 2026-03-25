package Eo;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.kakao.talk.application.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyMentionSpan.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LEo/p;", "Landroid/text/style/CharacterStyle;", "<init>", "()V", "Landroid/text/TextPaint;", "tp", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p extends CharacterStyle {
    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp2) {
        Intrinsics.j(tp2, "tp");
        App appG = com.kakao.talk.activity.b.d.a().g();
        if (appG == null) {
            appG = App.I.a();
        }
        l00.a aVarA = l00.b.a(appG, false);
        tp2.bgColor = aVarA.b();
        tp2.setColor(aVarA.a());
    }
}
