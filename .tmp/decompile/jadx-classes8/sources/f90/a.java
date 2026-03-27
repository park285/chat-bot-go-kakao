package f90;

import android.content.Context;
import c3.h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ry0.M;

/* JADX INFO: compiled from: PayOAuthStorageModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "Lc3/h;", "Lh3/f;", "b", "Lkotlin/properties/ReadOnlyProperty;", "(Landroid/content/Context;)Lc3/h;", "accountDataStore", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final /* synthetic */ KProperty<Object>[] a = {Reflection.l(new PropertyReference1Impl(a.class, "accountDataStore", "getAccountDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1))};
    public static final ReadOnlyProperty b = g3.a.b("encrypted_app", (d3.b) null, (Function1) null, (M) null, 14, (Object) null);

    public static final h<h3.f> b(Context context) {
        return (h) b.getValue(context, a[0]);
    }
}
