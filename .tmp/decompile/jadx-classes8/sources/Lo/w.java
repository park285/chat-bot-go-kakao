package Lo;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.kakao.talk.application.App;
import com.kakao.talk.log.noncrash.DataStoreNonCrashException;
import h3.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.M;

/* JADX INFO: compiled from: ChatBotPreference.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LLo/w;", "Lr50/d;", "<init>", "()V", "Landroid/content/Context;", "Lc3/h;", "Lh3/f;", "E", "Lkotlin/properties/ReadOnlyProperty;", "c", "(Landroid/content/Context;)Lc3/h;", "chatBotDataStore", "F", "Lc3/h;", "getDataStore", "()Lc3/h;", "dataStore", "Lh3/f$a;", "", "d", "()Lh3/f$a;", "KEY_LAST_CHATBOT_RANKING_UPDATE_TIME", "LZ40/a;", "e", "()LZ40/a;", "lastChatBotRankingUpdateTime", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w implements r50.d {
    public static final w C;
    public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(w.class, "chatBotDataStore", "getChatBotDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final ReadOnlyProperty chatBotDataStore;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final c3.h<h3.f> dataStore;
    public static final int G;

    static {
        w wVar = new w();
        C = wVar;
        chatBotDataStore = d.b.P(wVar, "ChatBot_DataStore.pref", wVar.defaultPreferencesCorruptionHandler(new Function1() { // from class: Lo.v
            public final Object invoke(Object obj) {
                return w.b((CorruptionException) obj);
            }
        }), (Function1) null, (M) null, 12, (Object) null);
        dataStore = wVar.c(App.I.a());
        G = 8;
    }

    public static final Unit b(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        InterfaceC1569i.a.a(C1560c.a.j(), new DataStoreNonCrashException("ChatBot_DataStore.pref has corrupted and then produce emptyPreferences.", corruptionException), null, 2, null);
        return Unit.a;
    }

    public final c3.h<h3.f> c(Context context) {
        return (c3.h) chatBotDataStore.getValue(context, D[0]);
    }

    public final f.a<Long> d() {
        return h3.i.f("last_chatbot_ranking_update_time");
    }

    public d3.b<h3.f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
        return d.b.r(this, function1);
    }

    public final Z40.a<Long> e() {
        return Z40.d.j(getDataStore(), d(), 0L);
    }

    public c3.h<h3.f> getDataStore() {
        return dataStore;
    }

    public ReadOnlyProperty<Context, c3.h<h3.f>> preferencesDataStorable(String str, d3.b<h3.f> bVar, Function1<? super Context, ? extends List<? extends c3.f<h3.f>>> function1, M m) {
        return d.b.O(this, str, bVar, function1, m);
    }
}
