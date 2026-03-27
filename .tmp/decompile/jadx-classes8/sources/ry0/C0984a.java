package ry0;

import Kp.b;
import Kp.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import ar.C1603b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Rq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseSharedPreference.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u00016B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010\u0012J\u001b\u00101\u001a\u00020\n2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020/¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010=\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010\u0015R$\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060?R\u00020\u00000>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030M8F¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006Q"}, d2 = {"LRq/a;", "", "", "key", "<init>", "(Ljava/lang/String;)V", "Landroid/content/SharedPreferences$Editor;", "t", "()Landroid/content/SharedPreferences$Editor;", "edit", "", "E", "(Landroid/content/SharedPreferences$Editor;)V", "editor", "", "p", "(Landroid/content/SharedPreferences$Editor;)Z", "j", "()V", "C", "D", "()Z", "value", "m", "(Ljava/lang/String;Ljava/lang/String;)V", "defaultValue", "y", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "k", "(Ljava/lang/String;I)V", "v", "(Ljava/lang/String;I)I", "n", "(Ljava/lang/String;Z)V", "r", "(Ljava/lang/String;Z)Z", "", "l", "(Ljava/lang/String;J)V", "w", "(Ljava/lang/String;J)J", "", "u", "(Ljava/lang/String;F)F", "B", "z", "", "protectedKeySet", "A", "(Ljava/util/Set;)V", "o", "(Ljava/lang/String;)Z", "Landroid/content/SharedPreferences;", "a", "Landroid/content/SharedPreferences;", "sharedPreferences", "b", "Landroid/content/SharedPreferences$Editor;", "c", "Z", "isCommitting", "", "LRq/a$a;", "d", "Ljava/util/Map;", "encryptedBundleMap", "Lar/b;", "e", "Lar/b;", "cipher", "Landroid/content/Context;", "s", "()Landroid/content/Context;", "context", "x", "()Ljava/util/Set;", "", "q", "()Ljava/util/Map;", "all", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C0984a {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SharedPreferences.Editor editor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isCommitting;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map<String, C0136a> encryptedBundleMap;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final C1603b cipher;

    /* JADX INFO: renamed from: Rq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseSharedPreference.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\b"}, d2 = {"LRq/a$a;", "", "", "a", "()V", "", "Ljava/lang/String;", "cache", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class C0136a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String cache;

        public final synchronized void a() {
            this.cache = null;
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    public C0984a(String str) {
        Intrinsics.j(str, "key");
        this.encryptedBundleMap = new HashMap();
        this.cipher = new C1603b(null, null, 0, 7, null);
        SharedPreferences sharedPreferences = s().getSharedPreferences(str, 0);
        this.sharedPreferences = sharedPreferences;
        this.editor = sharedPreferences.edit();
    }

    public final void A(Set<String> protectedKeySet) {
        Intrinsics.j(protectedKeySet, "protectedKeySet");
        SharedPreferences.Editor editorT = t();
        for (String str : this.sharedPreferences.getAll().keySet()) {
            if (!protectedKeySet.contains(str)) {
                editorT.remove(str);
            }
        }
        E(editorT);
    }

    public final void B(String key) {
        Intrinsics.j(key, "key");
        SharedPreferences.Editor editorT = t();
        editorT.remove(key);
        E(editorT);
    }

    public final void C() {
        E(t());
        this.isCommitting = false;
    }

    public final boolean D() {
        boolean zP = p(t());
        this.isCommitting = false;
        return zP;
    }

    public final void E(SharedPreferences.Editor edit) {
        edit.apply();
    }

    public final void j() {
        this.isCommitting = true;
    }

    public final void k(String key, int value) {
        Intrinsics.j(key, "key");
        SharedPreferences.Editor editorT = t();
        editorT.putInt(key, value);
        if (this.isCommitting) {
            return;
        }
        E(editorT);
    }

    public final void l(String key, long value) {
        Intrinsics.j(key, "key");
        SharedPreferences.Editor editorT = t();
        editorT.putLong(key, value);
        if (this.isCommitting) {
            return;
        }
        E(editorT);
    }

    public final void m(String key, String value) {
        Intrinsics.j(key, "key");
        SharedPreferences.Editor editorT = t();
        editorT.putString(key, value);
        if (this.isCommitting) {
            return;
        }
        E(editorT);
    }

    public final void n(String key, boolean value) {
        Intrinsics.j(key, "key");
        SharedPreferences.Editor editorT = t();
        editorT.putBoolean(key, value);
        if (this.isCommitting) {
            return;
        }
        E(editorT);
    }

    public final boolean o(String key) {
        Intrinsics.j(key, "key");
        return this.sharedPreferences.contains(key);
    }

    public final boolean p(SharedPreferences.Editor editor) {
        return editor.commit();
    }

    public final Map<String, ?> q() {
        Map<String, ?> all = this.sharedPreferences.getAll();
        Intrinsics.i(all, "getAll(...)");
        return all;
    }

    public final boolean r(String key, boolean defaultValue) {
        Intrinsics.j(key, "key");
        return this.sharedPreferences.getBoolean(key, defaultValue);
    }

    public final Context s() {
        return c.b(b.a);
    }

    public final SharedPreferences.Editor t() {
        if (this.isCommitting) {
            return this.editor;
        }
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Intrinsics.i(editorEdit, "edit(...)");
        return editorEdit;
    }

    public final float u(String key, float defaultValue) {
        Intrinsics.j(key, "key");
        return this.sharedPreferences.getFloat(key, defaultValue);
    }

    public final int v(String key, int defaultValue) {
        Intrinsics.j(key, "key");
        return this.sharedPreferences.getInt(key, defaultValue);
    }

    public final long w(String key, long defaultValue) {
        Intrinsics.j(key, "key");
        return this.sharedPreferences.getLong(key, defaultValue);
    }

    public Set<String> x() {
        return new HashSet();
    }

    public final String y(String key, String defaultValue) {
        Intrinsics.j(key, "key");
        return this.sharedPreferences.getString(key, defaultValue);
    }

    public void z() {
        A(x());
        synchronized (this.encryptedBundleMap) {
            try {
                Iterator<C0136a> it = this.encryptedBundleMap.values().iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
