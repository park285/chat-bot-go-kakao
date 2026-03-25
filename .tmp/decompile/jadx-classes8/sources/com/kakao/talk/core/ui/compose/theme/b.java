package com.kakao.talk.core.ui.compose.theme;

import android.content.Context;
import androidx.compose.runtime.l;
import com.kakao.talk.core.ui.compose.theme.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TalkThemeType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/compose/theme/b;", "Lcom/kakao/talk/core/ui/compose/theme/c;", "<init>", "()V", "Landroid/content/Context;", "context", "", "c", "(Landroid/content/Context;)Z", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements c {
    public static final b a = new b();

    @Override // com.kakao.talk.core.ui.compose.theme.c
    public z1.b a(Context context, Context context2, int i, l lVar, int i2) {
        return c.a.b(this, context, context2, i, lVar, i2);
    }

    @Override // com.kakao.talk.core.ui.compose.theme.c
    public long b(Context context, Context context2, int i, l lVar, int i2) {
        return c.a.a(this, context, context2, i, lVar, i2);
    }

    @Override // com.kakao.talk.core.ui.compose.theme.c
    public boolean c(Context context) {
        Intrinsics.j(context, "context");
        return false;
    }
}
