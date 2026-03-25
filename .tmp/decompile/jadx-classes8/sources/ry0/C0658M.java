package ry0;

import D2.c;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Fp.M, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Connections.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u000b\u001a\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroid/content/Intent;", "", "b", "(Landroid/content/Intent;)Ljava/util/List;", "intents", "d", "(Landroid/content/Intent;Ljava/util/List;)Landroid/content/Intent;", "a", "(Landroid/content/Intent;)Landroid/content/Intent;", "intent", "c", "(Landroid/content/Intent;Landroid/content/Intent;)Landroid/content/Intent;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
public final class C0658M {
    public static final Intent a(Intent intent) {
        Intrinsics.j(intent, "<this>");
        return (Intent) c.c(intent, "ConnectManager.ACTION_SEND_INTENT", Intent.class);
    }

    public static final List<Intent> b(Intent intent) {
        Intrinsics.j(intent, "<this>");
        ArrayList arrayListB = c.b(intent, "ConnectManager.ACTION_SEND_MULTIPLE_INTENTS", Intent.class);
        return arrayListB == null ? CollectionsKt.emptyList() : arrayListB;
    }

    public static final Intent c(Intent intent, Intent intent2) {
        Intrinsics.j(intent, "<this>");
        Intrinsics.j(intent2, "intent");
        Intent intentPutExtra = intent.putExtra("ConnectManager.ACTION_SEND_INTENT", intent2);
        Intrinsics.i(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public static final Intent d(Intent intent, List<? extends Intent> list) {
        Intrinsics.j(intent, "<this>");
        Intrinsics.j(list, "intents");
        Intent intentPutParcelableArrayListExtra = intent.putParcelableArrayListExtra("ConnectManager.ACTION_SEND_MULTIPLE_INTENTS", new ArrayList<>(list));
        Intrinsics.i(intentPutParcelableArrayListExtra, "putParcelableArrayListExtra(...)");
        return intentPutParcelableArrayListExtra;
    }
}
