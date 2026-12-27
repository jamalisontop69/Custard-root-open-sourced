package S1;

import A.z;
import B.j;
import E1.e;
import F1.x;
import G.AbstractC0098y;
import G.C0083l;
import G.C0096w;
import G.E0;
import G.Q;
import G.t0;
import G.u0;
import G.y0;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0140q;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import J.W0;
import J.Z;
import J.r;
import L1.i;
import M1.A;
import M1.C0181o;
import M1.InterfaceC0190y;
import O0.k;
import R1.q;
import S0.C0204a;
import V.o;
import V1.AbstractC0212d;
import V1.C;
import V1.C0213e;
import V1.H;
import V1.t;
import Y1.B;
import Y1.C0227b0;
import Y1.C0228c;
import Y1.C0231d0;
import Y1.C0237g0;
import Y1.C0240i;
import Y1.C0246l;
import Y1.C0249m0;
import Y1.C0251n0;
import Y1.C0255p0;
import Y1.C0258r0;
import Y1.F;
import Y1.M;
import Y1.W;
import Y1.Y;
import Y1.e1;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import konata.app.R;
import p006c0.C0316s;
import p007c1.u;
import p021i.E;
import p021i.y;
import p027k.C0357c;
import p027k.C0358d;
import p027k.C0361g;
import p027k.C0362h;
import p027k.C0365k;
import p027k.C0369o;
import p027k.C0370p;
import p027k.O;
import p027k.w;
import p030l.e0;
import p030l.k0;
import p030l.m0;
import p030l.p0;
import p031l0.c;
import p033m.a0;
import p033m.i0;
import p033m.n0;
import p037n0.h;
import p039o.C0453m;
import p039o.InterfaceC0456n0;
import p039o.N;
import p039o.S;
import p039o.T;
import p041o1.f;
import p041o1.g;
import p045r.AbstractC0480c;
import p045r.InterfaceC0483f;
import p045r.InterfaceC0485h;
import p050s1.d;
import p050s1.l;
import p050s1.m;
import p050s1.n;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p054u.C0570p;
import p054u.InterfaceC0571q;
import p054u.J;
import p054u.L;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0034 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0053
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object A(p037n0.D r8, p062w1.d r9) {
        /*
            boolean r0 = r9 instanceof p036n.d
            if (r0 == 0) goto L13
            r0 = r9
            n.d r0 = (p036n.d) r0
            int r1 = r0.f5632m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5632m = r1
            goto L18
        L13:
            n.d r0 = new n.d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f5631l
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f5632m
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            n0.D r8 = r0.f5630k
            S0.h.R(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            S0.h.R(r9)
        L34:
            r0.f5630k = r8
            r0.f5632m = r3
            n0.j r9 = p037n0.j.f5707i
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            n0.i r9 = (p037n0.i) r9
            int r2 = r9.f5704c
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.util.List r9 = r9.a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            n0.s r6 = (p037n0.s) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.f5722h
            if (r7 != 0) goto L34
            boolean r6 = r6.f5718d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.b.A(n0.D, w1.d):java.lang.Object");
    }

    public static void B(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 > i3) {
                throw new IllegalArgumentException(j.g("fromIndex: ", i2, " > toIndex: ", i3));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
    }

    public static InterfaceC0119f0 C() {
        return C0114d.M(m.a, Z.f1889j);
    }

    public static KeyPair D(Context context) throws NoSuchAlgorithmException, IOException {
        F1.j.e(context, "context");
        File file = new File(context.getFilesDir(), "adbkey");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        if (file.exists()) {
            try {
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(i.r0(K1.j.P(file)).toString(), 0)));
                F1.j.c(privateKeyGeneratePrivate, "null cannot be cast to non-null type java.security.interfaces.RSAPrivateCrtKey");
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) privateKeyGeneratePrivate;
                keyPairGenerateKeyPair = new KeyPair(KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent())), rSAPrivateCrtKey);
            } catch (Throwable unused) {
            }
        }
        File file2 = new File(context.getFilesDir(), "adbkey.pub");
        F1.j.b(keyPairGenerateKeyPair);
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        F1.j.c(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKey;
        BigInteger modulus = rSAPublicKey.getModulus();
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(524).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(2048);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(32);
        byteBufferOrder.putInt(modulus.negate().modInverse(bigIntegerShiftLeft).mod(bigIntegerShiftLeft).intValue());
        byte[] byteArray = modulus.toByteArray();
        byte[] bArr = new byte[256];
        System.arraycopy(byteArray, byteArray.length > 256 ? byteArray.length - 256 : 0, bArr, byteArray.length > 256 ? 0 : 256 - byteArray.length, byteArray.length > 256 ? 256 : byteArray.length);
        byteBufferOrder.put(bArr);
        byte[] byteArray2 = bigInteger.shiftLeft(4096).mod(modulus).toByteArray();
        byte[] bArr2 = new byte[256];
        System.arraycopy(byteArray2, byteArray2.length > 256 ? byteArray2.length - 256 : 0, bArr2, byteArray2.length <= 256 ? 256 - byteArray2.length : 0, byteArray2.length <= 256 ? byteArray2.length : 256);
        byteBufferOrder.put(bArr2);
        byteBufferOrder.putInt(rSAPublicKey.getPublicExponent().intValue());
        byte[] bArrArray = byteBufferOrder.array();
        F1.j.d(bArrArray, "array(...)");
        String strEncodeToString = Base64.encodeToString(bArrArray, 2);
        F1.j.d(strEncodeToString, "encodeToString(...)");
        K1.j.V(file2, strEncodeToString);
        String strEncodeToString2 = Base64.encodeToString(keyPairGenerateKeyPair.getPrivate().getEncoded(), 2);
        F1.j.d(strEncodeToString2, "encodeToString(...)");
        K1.j.V(file, strEncodeToString2);
        return keyPairGenerateKeyPair;
    }

    public static final boolean E(int i2, int i3) {
        return i2 == i3;
    }

    public static final f F(View view) {
        F1.j.e(view, "<this>");
        return (f) K1.i.X(K1.i.Z(K1.i.Y(view, g.f6111j), g.f6112k));
    }

    public static final long G(long j2) {
        if (j2 != 9205357640488583168L) {
            return v(Float.intBitsToFloat((int) (j2 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j2 & 4294967295L)) / 2.0f);
        }
        a.V();
        throw null;
    }

    public static final boolean H(long j2) {
        return (j2 & 9223372034707292159L) != 9205357640488583168L;
    }

    public static final boolean I(long j2) {
        return (j2 & 9223372034707292159L) == 9205357640488583168L;
    }

    public static d J(E1.a aVar) {
        l lVar = l.a;
        n nVar = new n();
        nVar.f6509h = aVar;
        nVar.f6510i = lVar;
        return nVar;
    }

    public static p050s1.j K(E1.a aVar) {
        F1.j.e(aVar, "initializer");
        return new p050s1.j(aVar);
    }

    public static final o L(o oVar, InterfaceC0571q interfaceC0571q, h hVar, boolean z2, k kVar, N n2, boolean z3, r rVar, int i2) {
        if (!z3) {
            rVar.U(-1890658823);
            rVar.r(false);
            return oVar;
        }
        rVar.U(-1890632411);
        boolean z4 = true;
        boolean z5 = ((((i2 & 112) ^ 48) > 32 && rVar.g(interfaceC0571q)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && rVar.g(hVar)) || (i2 & 384) == 256) | ((((i2 & 7168) ^ 3072) > 2048 && rVar.h(z2)) || (i2 & 3072) == 2048) | ((((57344 & i2) ^ 24576) > 16384 && rVar.g(kVar)) || (i2 & 24576) == 16384);
        if ((((458752 & i2) ^ 196608) <= 131072 || !rVar.g(n2)) && (i2 & 196608) != 131072) {
            z4 = false;
        }
        boolean z6 = z5 | z4;
        Object objK = rVar.K();
        if (z6 || objK == C0132m.a) {
            objK = new C0570p(interfaceC0571q, hVar, z2, kVar, n2);
            rVar.e0(objK);
        }
        o oVarG = oVar.g((C0570p) objK);
        rVar.r(false);
        return oVarG;
    }

    public static H M(Context context) {
        F1.j.e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("tiramisu_settings", 0);
        F1.j.d(sharedPreferences, "getSharedPreferences(...)");
        boolean z2 = sharedPreferences.getBoolean("root_on_boot", true);
        boolean z3 = sharedPreferences.getBoolean("auto_open_manager", true);
        boolean z4 = sharedPreferences.getBoolean("keep_screen_on", true);
        boolean z5 = sharedPreferences.getBoolean("auto_shell_on_root", true);
        int i2 = sharedPreferences.getInt("crash_stalls", 0);
        boolean z6 = sharedPreferences.getBoolean("frida", false);
        String string = sharedPreferences.getString("theme", "tiramisu");
        return new H(z2, z3, z4, z5, i2, z6, string != null ? string : "tiramisu", sharedPreferences.getBoolean("auto_check_updates", true));
    }

    public static String P(KeyPair keyPair) {
        String strEncodeToString = Base64.encodeToString(keyPair.getPrivate().getEncoded(), 2);
        StringBuilder sb = new StringBuilder("-----BEGIN PRIVATE KEY-----\n");
        int i2 = 0;
        while (i2 < strEncodeToString.length()) {
            int iMin = Math.min(i2 + 64, strEncodeToString.length());
            sb.append((CharSequence) strEncodeToString, i2, iMin);
            sb.append('\n');
            i2 = iMin;
        }
        sb.append("-----END PRIVATE KEY-----\n");
        String string = sb.toString();
        F1.j.d(string, "toString(...)");
        return string;
    }

    public static String Q(Context context) {
        F1.j.e(context, "context");
        File file = new File(context.getFilesDir(), "adbkey.pub");
        if (!file.exists()) {
            return null;
        }
        return i.r0(K1.j.P(file)).toString() + " tiramisu\n";
    }

    public static final n0 S(r rVar) {
        Object[] objArr = new Object[0];
        z zVar = n0.f5519i;
        boolean zE = rVar.e(0);
        Object objK = rVar.K();
        if (zE || objK == C0132m.a) {
            objK = new i0(0);
            rVar.e0(objK);
        }
        return (n0) c.O(objArr, zVar, (E1.a) objK, rVar, 0, 4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object T(InterfaceC0456n0 interfaceC0456n0, float f2, p062w1.d dVar) {
        S s2;
        F1.r rVar;
        if (dVar instanceof S) {
            s2 = (S) dVar;
            int i2 = s2.f5912m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s2.f5912m = i2 - Integer.MIN_VALUE;
            } else {
                s2 = new S(dVar);
            }
        } else {
            s2 = new S(dVar);
        }
        Object obj = s2.f5911l;
        Object obj2 = p065x1.a.f7495h;
        int i3 = s2.f5912m;
        if (i3 == 0) {
            S0.h.R(obj);
            F1.r rVar2 = new F1.r();
            e t2 = new T(rVar2, f2, null);
            s2.f5910k = rVar2;
            s2.f5912m = 1;
            if (interfaceC0456n0.c(a0.f5448h, t2, s2) == obj2) {
                return obj2;
            }
            rVar = rVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = s2.f5910k;
            S0.h.R(obj);
        }
        return new Float(rVar.f802h);
    }

    public static final void U(View view, f fVar) {
        F1.j.e(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, fVar);
    }

    public static void V(Window window, boolean z2) {
        if (Build.VERSION.SDK_INT >= 30) {
            u.a(window, z2);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z2 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static final Object W(q qVar, q qVar2, e eVar) throws Throwable {
        Object c0181o;
        Object objX;
        try {
            x.d(2, eVar);
            c0181o = eVar.i(qVar2, qVar);
        } catch (Throwable th) {
            c0181o = new C0181o(th, false);
        }
        p065x1.a aVar = p065x1.a.f7495h;
        if (c0181o == aVar || (objX = qVar.X(c0181o)) == A.f2201e) {
            return aVar;
        }
        if (objX instanceof C0181o) {
            throw ((C0181o) objX).a;
        }
        return A.u(objX);
    }

    public static final void X(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void Y(String str) {
        throw new IllegalStateException(str);
    }

    public static final void Z(String str) {
        throw new IllegalStateException(str);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v84 ??, still in use, count: 1, list:
          (r1v84 ?? I:java.lang.Object) from 0x056a: INVOKE (r14v13 ?? I:J.r), (r1v84 ?? I:java.lang.Object) VIRTUAL call: J.r.e0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v84 ??, still in use, count: 1, list:
          (r1v84 ?? I:java.lang.Object) from 0x056a: INVOKE (r14v13 ?? I:J.r), (r1v84 ?? I:java.lang.Object) VIRTUAL call: J.r.e0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r73v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public static o a0(o oVar, n0 n0Var) {
        return V.a.b(oVar, new androidx.compose.foundation.e(n0Var, false, null, true));
    }

    public static final void b(T.q qVar, Handler handler, String str) {
        e(handler, new W1.m(qVar, 5, str));
    }

    public static final void c(final InterfaceC0119f0 interfaceC0119f0, final InterfaceC0119f0 interfaceC0119f1, final InterfaceC0119f0 interfaceC0119f2, final InterfaceC0119f0 interfaceC0119f3, final T.q qVar, final Context context, final Handler handler) {
        if (d(interfaceC0119f0)) {
            return;
        }
        interfaceC0119f0.setValue(Boolean.TRUE);
        interfaceC0119f1.setValue(null);
        new Thread(new Runnable() { // from class: Y1.b
            @Override // java.lang.Runnable
            public final void run() {
                C0213e c0213e;
                Object next;
                Context context2 = context;
                InterfaceC0119f0 interfaceC0119f4 = interfaceC0119f2;
                Handler handler2 = handler;
                InterfaceC0119f0 interfaceC0119f5 = interfaceC0119f3;
                T.q qVar2 = qVar;
                InterfaceC0119f0 interfaceC0119f6 = interfaceC0119f1;
                InterfaceC0119f0 interfaceC0119f7 = interfaceC0119f0;
                try {
                    try {
                        F1.u uVar = new F1.u();
                        String strF = S1.b.f(context2, interfaceC0119f4, handler2);
                        uVar.f805h = strF;
                        if (strF == null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((List) interfaceC0119f5.getValue()).iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!(!((W1.h) next).f3216c));
                            W1.h hVar = (W1.h) next;
                            if (hVar != null) {
                                arrayList.add(hVar.a + ":" + hVar.f3215b);
                            }
                            W1.b bVar = W1.b.a;
                            for (String str : bVar.c(context2)) {
                                if (!arrayList.contains(str)) {
                                    arrayList.add(str);
                                }
                            }
                            for (Object obj : arrayList) {
                                F1.j.d(obj, "next(...)");
                                String str2 = (String) obj;
                                S1.b.b(qVar2, handler2, "connecting " + str2 + " ...");
                                String string = L1.i.r0(bVar.b(context2, str2, 8).f3205b).toString();
                                if (string.length() == 0) {
                                    string = "(no output)";
                                }
                                S1.b.b(qVar2, handler2, string);
                                String strF2 = S1.b.f(context2, interfaceC0119f4, handler2);
                                uVar.f805h = strF2;
                                if (strF2 != null) {
                                    break;
                                }
                            }
                        }
                        S1.b.e(handler2, new W1.m(uVar, 3, interfaceC0119f6));
                        c0213e = new C0213e(interfaceC0119f7, 9);
                    } catch (Exception e2) {
                        S1.b.e(handler2, new C0230d(e2, interfaceC0119f6, 1));
                        c0213e = new C0213e(interfaceC0119f7, 9);
                    }
                    S1.b.e(handler2, c0213e);
                } catch (Throwable th) {
                    S1.b.e(handler2, new C0213e(interfaceC0119f7, 9));
                    throw th;
                }
            }
        }).start();
    }

    public static final boolean d(InterfaceC0119f0 interfaceC0119f0) {
        return ((Boolean) interfaceC0119f0.getValue()).booleanValue();
    }

    public static final void e(Handler handler, E1.a aVar) {
        if (F1.j.a(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.b();
        } else {
            handler.post(new R0.a(aVar, 5));
        }
    }

    public static final String f(Context context, InterfaceC0119f0 interfaceC0119f0, Handler handler) {
        Object objT;
        try {
            W1.b bVar = W1.b.a;
            Context applicationContext = context.getApplicationContext();
            F1.j.d(applicationContext, "getApplicationContext(...)");
            objT = bVar.f(applicationContext);
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = null;
        }
        String str = (String) objT;
        e(handler, new C0228c(str, interfaceC0119f0, 1));
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r23v0, types: [E1.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r27v0, types: [J.r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [T.q] */
    public static final void g(k0 k0Var, o oVar, E1.c cVar, V.c cVar2, E1.c cVar3, R.a aVar, r rVar, int i2) {
        y yVar;
        T.q qVar;
        Object obj;
        ?? r14;
        int i3;
        rVar.W(-114689412);
        int i4 = (i2 & 6) == 0 ? (rVar.g(k0Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar.g(cVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar.i(cVar3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= rVar.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && rVar.A()) {
            rVar.P();
        } else {
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objK = rVar.K();
            Object obj2 = C0132m.a;
            if (z2 || objK == obj2) {
                objK = new C0370p(k0Var, cVar2);
                rVar.e0(objK);
            }
            C0370p c0370p = (C0370p) objK;
            boolean z3 = i5 == 4;
            Object objK2 = rVar.K();
            Object obj3 = objK2;
            if (z3 || objK2 == obj2) {
                Object[] objArr = {k0Var.c()};
                T.q qVar2 = new T.q();
                qVar2.addAll(p053t1.k.g0(objArr));
                rVar.e0(qVar2);
                obj3 = qVar2;
            }
            T.q qVar3 = (T.q) obj3;
            boolean z4 = i5 == 4;
            Object objK3 = rVar.K();
            if (z4 || objK3 == obj2) {
                long[] jArr = E.a;
                objK3 = new y();
                rVar.e0(objK3);
            }
            y yVar2 = (y) objK3;
            if (!qVar3.contains(k0Var.c())) {
                qVar3.clear();
                qVar3.add(k0Var.c());
            }
            Object objC = k0Var.c();
            C0135n0 c0135n0 = k0Var.f5261d;
            if (F1.j.a(objC, c0135n0.getValue())) {
                if (qVar3.size() != 1 || !F1.j.a(qVar3.get(0), k0Var.c())) {
                    qVar3.clear();
                    qVar3.add(k0Var.c());
                }
                if (yVar2.f4964e != 1 || yVar2.b(k0Var.c())) {
                    yVar2.a();
                }
                c0370p.f5075b = cVar2;
            }
            if (!F1.j.a(k0Var.c(), c0135n0.getValue()) && !qVar3.contains(c0135n0.getValue())) {
                ListIterator listIterator = qVar3.listIterator();
                int i6 = 0;
                while (true) {
                    T.u uVar = (T.u) listIterator;
                    if (!uVar.hasNext()) {
                        i3 = -1;
                        i6 = -1;
                        break;
                    }
                    Object objK4 = cVar3.k(uVar.next());
                    ListIterator listIterator2 = listIterator;
                    if (F1.j.a(objK4, cVar3.k(c0135n0.getValue()))) {
                        i3 = -1;
                        break;
                    } else {
                        i6++;
                        listIterator = listIterator2;
                    }
                }
                if (i6 == i3) {
                    qVar3.add(c0135n0.getValue());
                } else {
                    qVar3.set(i6, c0135n0.getValue());
                }
            }
            if (yVar2.b(c0135n0.getValue()) && yVar2.b(k0Var.c())) {
                rVar.U(915535767);
                rVar.r(false);
                yVar = yVar2;
                qVar = qVar3;
                obj = obj2;
                r14 = 0;
            } else {
                boolean z5 = false;
                rVar.U(912931457);
                yVar2.a();
                int i7 = 0;
                for (int size = qVar3.size(); i7 < size; size = size) {
                    Object obj4 = qVar3.get(i7);
                    y yVar3 = yVar2;
                    T.q qVar4 = qVar3;
                    yVar3.i(obj4, R.f.b(885640742, new C0361g(k0Var, obj4, cVar, c0370p, qVar4, aVar), rVar));
                    i7++;
                    yVar2 = yVar3;
                    obj2 = obj2;
                    z5 = z5;
                    qVar3 = qVar4;
                }
                yVar = yVar2;
                qVar = qVar3;
                obj = obj2;
                boolean z6 = z5;
                rVar.r(z6);
                r14 = z6;
            }
            boolean zG = rVar.g(k0Var.f()) | rVar.g(c0370p);
            Object objK5 = rVar.K();
            if (zG || objK5 == obj) {
                objK5 = (w) cVar.k(c0370p);
                rVar.e0(objK5);
            }
            w wVar = (w) objK5;
            c0370p.getClass();
            boolean zG2 = rVar.g(c0370p);
            Object objK6 = rVar.K();
            if (zG2 || objK6 == obj) {
                objK6 = C0114d.M(Boolean.FALSE, Z.f1892m);
                rVar.e0(objK6);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK6;
            InterfaceC0119f0 interfaceC0119f0P = C0114d.P(wVar.f5087d, rVar);
            k0 k0Var2 = c0370p.a;
            if (F1.j.a(k0Var2.c(), k0Var2.f5261d.getValue())) {
                interfaceC0119f0.setValue(Boolean.FALSE);
            } else if (interfaceC0119f0P.getValue() != null) {
                interfaceC0119f0.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) interfaceC0119f0.getValue()).booleanValue();
            o oVarS = V.l.f3043b;
            if (zBooleanValue) {
                rVar.U(249037309);
                e0 e0VarA = m0.a(c0370p.a, p0.f5294h, null, rVar, 0, 2);
                boolean zG3 = rVar.g(e0VarA);
                Object objK7 = rVar.K();
                if (zG3 || objK7 == obj) {
                    O o2 = (O) interfaceC0119f0P.getValue();
                    if (o2 == null || o2.a) {
                        oVarS = a.s(oVarS);
                    }
                    objK7 = oVarS.g(new C0369o(c0370p, e0VarA, interfaceC0119f0P));
                    rVar.e0(objK7);
                }
                oVarS = (o) objK7;
                rVar.r(r14);
            } else {
                rVar.U(249353726);
                rVar.r(r14);
            }
            o oVarG = oVar.g(oVarS);
            Object objK8 = rVar.K();
            if (objK8 == obj) {
                objK8 = new C0365k(c0370p);
                rVar.e0(objK8);
            }
            C0365k c0365k = (C0365k) objK8;
            int i8 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            o oVarD = V.a.d(rVar, oVarG);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, c0365k);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i8))) {
                j.m(i8, rVar, i8, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            rVar.U(-1491001814);
            int size2 = qVar.size();
            ?? r18 = qVar;
            for (?? r2 = r14; r2 < size2; r2++) {
                ?? r3 = r18;
                Object obj5 = r3.get(r2);
                rVar.Q(1908315325, r14, cVar3.k(obj5), null);
                e eVar = (e) yVar.e(obj5);
                if (eVar == null) {
                    rVar.U(-971711888);
                } else {
                    rVar.U(1908317105);
                    eVar.i(rVar, Integer.valueOf((int) r14));
                }
                rVar.r(r14);
                rVar.r(r14);
                r18 = r3;
            }
            rVar.r(r14);
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0362h(k0Var, oVar, cVar, cVar2, cVar3, aVar, i2);
        }
    }

    public static final void h(p050s1.f fVar, o oVar, E1.c cVar, V.c cVar2, String str, E1.c cVar3, R.a aVar, r rVar, int i2) {
        int i3;
        o oVar2;
        V.c cVar4;
        E1.c cVar5;
        rVar.W(2132720749);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.g(fVar) : rVar.i(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= rVar.i(cVar) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= rVar.g(str) ? 16384 : 8192;
        }
        int i6 = i5 | 196608;
        if ((1572864 & i2) == 0) {
            i6 |= rVar.i(aVar) ? 1048576 : 524288;
        }
        if ((599187 & i6) == 599186 && rVar.A()) {
            rVar.P();
            oVar2 = oVar;
            cVar4 = cVar2;
            cVar5 = cVar3;
        } else {
            V.l lVar = V.l.f3043b;
            V.g gVar = V.b.f3021h;
            C0357c c0357c = C0357c.f5028j;
            k0 k0VarC = m0.c(fVar, str, rVar, (i6 & 14) | ((i6 >> 9) & 112));
            int i7 = i6 & 8176;
            int i8 = i6 >> 3;
            g(k0VarC, lVar, cVar, gVar, c0357c, aVar, rVar, i7 | (57344 & i8) | (i8 & 458752));
            oVar2 = lVar;
            cVar4 = gVar;
            cVar5 = c0357c;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0358d(fVar, oVar2, cVar, cVar4, str, cVar5, aVar, i2);
        }
    }

    public static final void i(o oVar, R.a aVar, r rVar, int i2) {
        int i3;
        rVar.W(-292777699);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            y0.a(oVar, ((t0) rVar.l(u0.a)).f1246c, ((C0316s) e1.f3598f.getValue()).a, 0.0f, a.b(1, ((C0096w) rVar.l(AbstractC0098y.a)).f1266B), R.f.b(-354953758, new C0227b0(aVar, 0), rVar), rVar, (i3 & 14) | 12582912, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new W(oVar, aVar, i2, 0);
        }
    }

    public static final void j(H h2, E1.c cVar, W1.r rVar, o oVar, r rVar2, int i2) {
        int i3;
        rVar2.W(-741587816);
        if ((i2 & 6) == 0) {
            i3 = (rVar2.g(h2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar2.i(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar2.i(rVar) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if ((i4 & 1171) == 1170 && rVar2.A()) {
            rVar2.P();
        } else {
            oVar = V.l.f3043b;
            i(oVar, R.f.b(835885664, new C0231d0(h2, cVar, (Context) rVar2.l(AndroidCompositionLocals_androidKt.f4208b), rVar, 0), rVar2), rVar2, ((i4 >> 9) & 14) | 48);
        }
        o oVar2 = oVar;
        C0152w0 c0152w0T = rVar2.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new t(h2, cVar, rVar, oVar2, i2);
        }
    }

    public static final void k(o oVar, E1.c cVar, r rVar, int i2) {
        int i3;
        rVar.W(-932836462);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            AbstractC0480c.b(rVar, androidx.compose.ui.draw.a.a(oVar, cVar));
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E0(i2, 5, oVar, cVar);
        }
    }

    public static final void l(H h2, E1.c cVar, E1.a aVar, r rVar, int i2) {
        int i3;
        F1.j.e(h2, "settings");
        F1.j.e(cVar, "onSettingsChange");
        F1.j.e(aVar, "onDismiss");
        rVar.W(-26351044);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(h2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(aVar) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            C0135n0 c0135n0 = Z1.d.a;
            G.p0.a(aVar, R.f.b(825079428, new V1.u(aVar, 1), rVar), null, null, null, M.f3425i, R.f.b(-795040951, new C0231d0(h2, cVar, (Z1.c) Z1.d.a.getValue(), context), rVar), null, 0L, 0L, 0L, 0L, 0.0f, null, rVar, ((i4 >> 6) & 14) | 1769520, 0, 16284);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new B(h2, cVar, aVar, i2, 1);
        }
    }

    public static final long m(float f2, float f3) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        int i2 = p003b0.a.f4361b;
        return jFloatToRawIntBits;
    }

    public static final void n(o oVar, r rVar, int i2) {
        rVar.W(1207032202);
        int i3 = i2 | 6;
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            oVar = V.l.f3043b;
            rVar.U(2053620129);
            Object objK = rVar.K();
            Z z2 = C0132m.a;
            Z z3 = Z.f1892m;
            if (objK == z2) {
                objK = C0114d.M(Boolean.FALSE, z3);
                rVar.e0(objK);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
            Object objE = j.e(rVar, false, 2053621761);
            if (objE == z2) {
                objE = C0114d.M(Boolean.FALSE, z3);
                rVar.e0(objE);
            }
            InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) objE;
            Object objE2 = j.e(rVar, false, 2053623433);
            if (objE2 == z2) {
                objE2 = C0114d.M(null, z3);
                rVar.e0(objE2);
            }
            InterfaceC0119f0 interfaceC0119f2 = (InterfaceC0119f0) objE2;
            rVar.r(false);
            Object objK2 = rVar.K();
            if (objK2 == z2) {
                J.A a = new J.A(C0114d.z(rVar));
                rVar.e0(a);
                objK2 = a;
            }
            InterfaceC0190y interfaceC0190y = ((J.A) objK2).f1728h;
            m mVar = m.a;
            rVar.U(2053645083);
            Object objK3 = rVar.K();
            if (objK3 == z2) {
                objK3 = new C0237g0(interfaceC0119f0, null);
                rVar.e0(objK3);
            }
            rVar.r(false);
            C0114d.e((e) objK3, rVar, mVar);
            i(oVar, R.f.b(-533165374, new C0231d0((R1.d) interfaceC0190y, interfaceC0119f2, interfaceC0119f0, interfaceC0119f1, 2), rVar), rVar, (i3 & 14) | 48);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new Y1.T(oVar, i2, 2);
        }
    }

    public static final void o(final W1.r rVar, final boolean z2, final boolean z3, final boolean z4, final E1.a aVar, final E1.a aVar2, final E1.a aVar3, final E1.a aVar4, final o oVar, r rVar2, final int i2) {
        int i3;
        long jD;
        rVar2.W(-2080040254);
        if ((i2 & 48) == 0) {
            i3 = (rVar2.h(z2) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar2.h(z3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar2.h(z4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar2.i(aVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar2.i(aVar2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= rVar2.i(aVar3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= rVar2.i(aVar4) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= rVar2.g(oVar) ? 67108864 : 33554432;
        }
        if ((i3 & 38347921) == 38347920 && rVar2.A()) {
            rVar2.P();
        } else {
            long j2 = F.a;
            long jB = C0316s.b(0.16f, j2);
            rVar2.U(1436481341);
            if (!z3) {
                if (z4) {
                    jB = C0316s.b(0.14f, F.f3358b);
                } else {
                    jB = z2 ? ((C0096w) rVar2.l(AbstractC0098y.a)).f1279c : ((C0316s) e1.f3596d.getValue()).a;
                }
            }
            rVar2.r(false);
            long j3 = j2;
            W0 w0A = p027k.N.a(jB, null, "rootCircle", rVar2, 384, 10);
            rVar2.U(1436489729);
            if (!z3) {
                if (z4) {
                    jD = F.f3358b;
                } else {
                    jD = z2 ? e1.d() : ((C0096w) rVar2.l(AbstractC0098y.a)).f1292q;
                }
                j3 = jD;
            }
            rVar2.r(false);
            i(oVar.g(androidx.compose.foundation.layout.d.a), R.f.b(139084282, new C0249m0(z3, z4, aVar2, w0A, z2, j3, aVar4, aVar, aVar3), rVar2), rVar2, 48);
        }
        C0152w0 c0152w0T = rVar2.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new e() { // from class: Y1.a0
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iW = C0114d.W(i2 | 1);
                    E1.a aVar5 = aVar4;
                    V.o oVar2 = oVar;
                    S1.b.o(rVar, z2, z3, z4, aVar, aVar2, aVar3, aVar5, oVar2, (J.r) obj, iW);
                    return p050s1.m.a;
                }
            };
        }
    }

    public static final long p(int i2) {
        long j2 = (((long) i2) << 32) | (((long) 0) & 4294967295L);
        int i3 = p031l0.a.f5363n;
        return j2;
    }

    public static final void q(J1.c cVar, o oVar, J j2, e eVar, r rVar, int i2) {
        int i3;
        rVar.W(2002163445);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(eVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            a.i(R.f.b(-1488997347, new androidx.compose.foundation.lazy.layout.b(j2, oVar, eVar, C0114d.P(cVar, rVar)), rVar), rVar, 6);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0083l(cVar, oVar, j2, eVar, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0268  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(o oVar, p048s.x xVar, p045r.J j2, boolean z2, C0453m c0453m, boolean z3, int i2, V.e eVar, InterfaceC0485h interfaceC0485h, V.f fVar, InterfaceC0483f interfaceC0483f, E1.c cVar, r rVar, int i3, int i4) {
        int i5;
        boolean z4;
        InterfaceC0483f interfaceC0483f2;
        boolean z5;
        int i6;
        V.f fVar2;
        r rVar2 = rVar;
        rVar2.W(620764179);
        if ((i3 & 6) == 0) {
            i5 = (rVar2.g(oVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar2.g(xVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= rVar2.g(j2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= rVar2.h(z2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= rVar2.h(true) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= rVar2.g(c0453m) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= rVar2.h(z3) ? 1048576 : 524288;
        }
        int i7 = i5 | 12582912;
        if ((i3 & 100663296) == 0) {
            i7 |= rVar2.g(eVar) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i7 |= rVar2.g(interfaceC0485h) ? 536870912 : 268435456;
        }
        int i8 = i4 | 54;
        if ((i4 & 384) == 0) {
            i8 |= rVar2.i(cVar) ? 256 : 128;
        }
        int i9 = i8;
        if ((i7 & 306783379) == 306783378 && (i9 & 147) == 146 && rVar.A()) {
            rVar.P();
            i6 = i2;
            fVar2 = fVar;
            interfaceC0483f2 = interfaceC0483f;
        } else {
            int i10 = (i7 >> 3) & 14;
            int i11 = i10 | ((i9 >> 3) & 112);
            InterfaceC0119f0 interfaceC0119f0P = C0114d.P(cVar, rVar);
            boolean z6 = false;
            boolean z7 = (((i11 & 14) ^ 6) > 4 && rVar2.g(xVar)) || (i11 & 6) == 4;
            Object objK = rVar.K();
            Z z8 = C0132m.a;
            if (z7 || objK == z8) {
                p048s.c cVar2 = new p048s.c();
                cVar2.a = C0114d.L(Integer.MAX_VALUE);
                cVar2.f6360b = C0114d.L(Integer.MAX_VALUE);
                Z z9 = Z.f1890k;
                objK = new Q(0, 2, W0.class, C0114d.E(new C0140q(C0114d.E(new C.H(interfaceC0119f0P, 5), z9), xVar, cVar2, 3), z9), "value", "getValue()Ljava/lang/Object;");
                rVar2.e0(objK);
            }
            J1.c cVar3 = (J1.c) objK;
            int i12 = i10 | ((i7 >> 9) & 112);
            boolean z10 = ((((i12 & 112) ^ 48) > 32 && rVar2.h(true)) || (i12 & 48) == 32) | ((((i12 & 14) ^ 6) > 4 && rVar2.g(xVar)) || (i12 & 6) == 4);
            Object objK2 = rVar.K();
            if (z10 || objK2 == z8) {
                objK2 = new p048s.d(xVar);
                rVar2.e0(objK2);
            }
            L l2 = (L) objK2;
            Object objK3 = rVar.K();
            if (objK3 == z8) {
                J.A a = new J.A(C0114d.z(rVar));
                rVar2.e0(a);
                objK3 = a;
            }
            InterfaceC0190y interfaceC0190y = ((J.A) objK3).f1728h;
            p006c0.y yVar = (p006c0.y) rVar2.l(AbstractC0596i0.f7263e);
            boolean z11 = !((Boolean) rVar2.l(AbstractC0596i0.f7277t)).booleanValue();
            int i13 = i7 & 7168;
            int i14 = i7 >> 6;
            int i15 = i9 << 21;
            int i16 = (i7 & 65520) | (i14 & 458752) | (i14 & 3670016) | (i15 & 29360128) | (i15 & 234881024) | (i7 & 1879048192);
            int i17 = i7;
            boolean z12 = ((((i16 & 896) ^ 384) > 256 && rVar2.g(j2)) || (i16 & 384) == 256) | ((((i16 & 112) ^ 48) > 32 && rVar2.g(xVar)) || (i16 & 48) == 32) | ((((i16 & 7168) ^ 3072) > 2048 && rVar2.h(z2)) || (i16 & 3072) == 2048);
            if (((57344 & i16) ^ 24576) > 16384 && rVar2.h(true)) {
                z4 = true;
            } else if ((i16 & 24576) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            interfaceC0483f2 = null;
            boolean zG = z12 | z4 | ((((i16 & 3670016) ^ 1572864) > 1048576 && rVar2.g(eVar)) || (i16 & 1572864) == 1048576) | (((i16 & 29360128) ^ 12582912) > 8388608 && rVar2.g(null)) | (((i16 & 234881024) ^ 100663296) > 67108864 && rVar2.g(null)) | ((((i16 & 1879048192) ^ 805306368) > 536870912 && rVar2.g(interfaceC0485h)) || (i16 & 805306368) == 536870912) | rVar2.g(yVar) | rVar2.h(z11);
            Object objK4 = rVar.K();
            if (zG || objK4 == z8) {
                z5 = true;
                p048s.m mVar = new p048s.m(xVar, j2, z2, cVar3, interfaceC0485h, null, z11, 0, (R1.d) interfaceC0190y, yVar, eVar, null);
                rVar2 = rVar;
                rVar2.e0(mVar);
                objK4 = mVar;
            } else {
                z5 = true;
            }
            e eVar2 = (e) objK4;
            N n2 = N.f5872h;
            o oVarA = androidx.compose.foundation.lazy.layout.c.a(oVar.g(xVar.f6475l).g(xVar.f6476m), cVar3, l2, n2, z3, z2);
            int i18 = i10 | ((i17 >> 18) & 112);
            boolean z13 = ((((i18 & 14) ^ 6) <= 4 || !rVar2.g(xVar)) && (i18 & 6) != 4) ? false : z5;
            if (((i18 & 112) ^ 48) > 32 && rVar2.e(0)) {
                z6 = z5;
            }
            boolean z14 = z13 | z6;
            Object objK5 = rVar.K();
            if (z14 || objK5 == z8) {
                objK5 = new p048s.f(xVar, 0);
                rVar2.e0(objK5);
            }
            q(cVar3, S0.h.L(L(oVarA, (p048s.f) objK5, xVar.f6478o, z2, (k) rVar2.l(AbstractC0596i0.f7270l), n2, z3, rVar, 512 | i13 | (i17 & 3670016)).g(xVar.f6477n.f4088i), xVar, n2, z3, z2, c0453m, xVar.f6470g, rVar), xVar.p, eVar2, rVar, 0);
            i6 = 0;
            fVar2 = interfaceC0483f2;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new p048s.k(oVar, xVar, j2, z2, c0453m, z3, i6, eVar, interfaceC0485h, fVar2, interfaceC0483f2, cVar, i3, i4);
        }
    }

    public static final void s(p051t.a aVar, o oVar, p051t.x xVar, p045r.J j2, boolean z2, InterfaceC0485h interfaceC0485h, InterfaceC0483f interfaceC0483f, C0453m c0453m, boolean z3, E1.c cVar, r rVar, int i2) {
        int i3;
        int i4;
        p051t.x xVar2;
        C0453m c0453mW;
        int i5;
        boolean z4;
        boolean z5;
        p051t.x xVar3;
        boolean z6;
        C0453m c0453m2;
        boolean z7;
        int i6 = 1;
        rVar.W(1485410512);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.g(j2) ? 2048 : 1024;
        }
        int i7 = i3 | 24576;
        if ((i2 & 196608) == 0) {
            i7 |= rVar.g(interfaceC0485h) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i7 |= rVar.g(interfaceC0483f) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i7 |= 4194304;
        }
        int i8 = i7 | 100663296;
        if ((805306368 & i2) == 0) {
            i8 |= rVar.i(cVar) ? 536870912 : 268435456;
        }
        int i9 = i8;
        if ((i9 & 306783379) == 306783378 && rVar.A()) {
            rVar.P();
            xVar3 = xVar;
            z6 = z2;
            c0453m2 = c0453m;
            z7 = z3;
        } else {
            rVar.R();
            int i10 = i2 & 1;
            Z z8 = C0132m.a;
            int i11 = 0;
            if (i10 == 0 || rVar.z()) {
                p051t.n nVar = p051t.y.a;
                Object[] objArr = new Object[0];
                z zVar = p051t.x.f6616t;
                boolean zE = rVar.e(0) | rVar.e(0);
                Object objK = rVar.K();
                if (zE || objK == z8) {
                    objK = new p048s.z(i11, i11, i6);
                    rVar.e0(objK);
                }
                i4 = 0;
                int i12 = i9 & (-29361025);
                xVar2 = (p051t.x) c.O(objArr, zVar, (E1.a) objK, rVar, 0, 4);
                c0453mW = S0.h.w(rVar);
                i5 = i12;
                z4 = true;
                z5 = false;
            } else {
                rVar.P();
                i5 = i9 & (-29361025);
                xVar2 = xVar;
                z5 = z2;
                c0453mW = c0453m;
                z4 = z3;
                i4 = 0;
            }
            rVar.s();
            int i13 = i5 >> 3;
            int i14 = (i5 & 14) | ((i5 >> 15) & 112) | (i13 & 896);
            int i15 = (((((i14 & 14) ^ 6) <= 4 || !rVar.g(aVar)) && (i14 & 6) != 4) ? i4 : 1) | (((((i14 & 112) ^ 48) <= 32 || !rVar.g(interfaceC0483f)) && (i14 & 48) != 32) ? i4 : 1);
            if ((((i14 & 896) ^ 384) <= 256 || !rVar.g(j2)) && (i14 & 384) != 256) {
                i6 = i4;
            }
            int i16 = i15 | i6;
            Object objK2 = rVar.K();
            if (i16 != 0 || objK2 == z8) {
                objK2 = new p051t.c(new H.g(j2, aVar, interfaceC0483f));
                rVar.e0(objK2);
            }
            int i17 = (i13 & 14) | 196608 | (i5 & 7168) | (57344 & i5) | (i13 & 29360128);
            int i18 = i5 << 9;
            S0.h.d(oVar, xVar2, (p051t.c) objK2, j2, z5, c0453mW, z4, interfaceC0485h, interfaceC0483f, cVar, rVar, i17 | (234881024 & i18) | (i18 & 1879048192), (i5 >> 27) & 14);
            xVar3 = xVar2;
            z6 = z5;
            c0453m2 = c0453mW;
            z7 = z4;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new p048s.m(aVar, oVar, xVar3, j2, z6, interfaceC0485h, interfaceC0483f, c0453m2, z7, cVar, i2);
        }
    }

    public static final void t(W1.r rVar, E1.a aVar, o oVar, r rVar2, int i2) {
        int i3;
        rVar2.W(-1087717976);
        if ((i2 & 6) == 0) {
            i3 = (rVar2.i(rVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar2.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar2.g(oVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar2.A()) {
            rVar2.P();
        } else {
            i(oVar, R.f.b(74741104, new C0246l(rVar, 1, aVar), rVar2), rVar2, ((i3 >> 6) & 14) | 48);
        }
        C0152w0 c0152w0T = rVar2.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new B(rVar, aVar, oVar, i2, 2);
        }
    }

    public static final void u(String str, r rVar, int i2) {
        int i3;
        rVar.W(118539346);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            p063x.d dVarA = p063x.e.a(16);
            long j2 = F.f3358b;
            y0.a(androidx.compose.foundation.layout.d.a, dVarA, C0316s.b(0.14f, j2), 0.0f, a.b(1, C0316s.b(0.5f, j2)), R.f.b(1156476525, new C0251n0(str, 0), rVar), rVar, 14156166, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0240i(i2, 2, str);
        }
    }

    public static final long v(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final void w(E1.c cVar, E1.a aVar, E1.a aVar2, E1.a aVar3, r rVar, int i2) {
        List list;
        rVar.W(-1246711421);
        int i3 = (i2 & 6) == 0 ? (rVar.i(cVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(aVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.i(aVar3) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            rVar.U(2123186865);
            Object objK = rVar.K();
            Z z2 = C0132m.a;
            if (objK == z2) {
                objK = C0114d.M("", Z.f1892m);
                rVar.e0(objK);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
            Object objE = j.e(rVar, false, 2123188921);
            if (objE == z2) {
                objE = p053t1.m.a0(new p050s1.f(new p050s1.k("root", "runtime root flow", c.B()), 0), new p050s1.f(new p050s1.k("tweaks", "system, home, input & network tweaks", H1.a.F()), 1), new p050s1.f(new p050s1.k("settings", "boot guards & behavior", H1.a.C()), 2), new p050s1.f(new p050s1.k("sukisu", "open the manager app", c.B()), 3), new p050s1.f(new p050s1.k("terminal", "open a root shell", c.E()), 4), new p050s1.f(new p050s1.k("adb", "pair and connect the headset", K1.j.G()), 5));
                rVar.e0(objE);
            }
            List list2 = (List) objE;
            rVar.r(false);
            if (i.g0((String) interfaceC0119f0.getValue())) {
                list = list2;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    p050s1.k kVar = (p050s1.k) ((p050s1.f) obj).f6499h;
                    if (i.a0((CharSequence) kVar.f6506h, (String) interfaceC0119f0.getValue(), true) || i.a0((CharSequence) kVar.f6507i, (String) interfaceC0119f0.getValue(), true)) {
                        arrayList.add(obj);
                    }
                }
                list = arrayList;
            }
            G.p0.a(aVar3, R.f.b(-181917749, new V1.u(aVar3, 0), rVar), null, null, null, AbstractC0212d.f3107b, R.f.b(-1109283632, new V1.w(interfaceC0119f0, list, aVar3, cVar, aVar, aVar2), rVar), null, 0L, 0L, 0L, 0L, 0.0f, null, rVar, ((i4 >> 9) & 14) | 1769520, 0, 16284);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new t(i2, aVar, aVar2, aVar3, cVar);
        }
    }

    public static final void x(W1.r rVar, final H h2, E1.c cVar, E1.a aVar, E1.a aVar2, r rVar2, int i2) {
        int i3;
        F1.j.e(rVar, "runner");
        F1.j.e(h2, "settings");
        F1.j.e(cVar, "onSettingsChange");
        F1.j.e(aVar, "onOpenManager");
        rVar2.W(1923570143);
        if ((i2 & 6) == 0) {
            i3 = (rVar2.i(rVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar2.g(h2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar2.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar2.i(aVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar2.A()) {
            rVar2.P();
        } else {
            Object obj = C0132m.a;
            Context context = (Context) rVar2.l(AndroidCompositionLocals_androidKt.f4208b);
            final View view = (View) rVar2.l(AndroidCompositionLocals_androidKt.f4212f);
            W1.o oVarR = rVar.r();
            final boolean z2 = oVarR == W1.o.f3235i;
            boolean z3 = oVarR == W1.o.f3236j && rVar.t();
            boolean z4 = oVarR == W1.o.f3237k;
            m mVar = m.a;
            rVar2.U(-414017323);
            boolean zI = rVar2.i(context) | rVar2.i(rVar);
            Object objK = rVar2.K();
            if (zI || objK == obj) {
                objK = new C0255p0(rVar, context, null);
                rVar2.e0(objK);
            }
            rVar2.r(false);
            C0114d.e((e) objK, rVar2, mVar);
            Boolean boolValueOf = Boolean.valueOf(z2);
            Boolean boolValueOf2 = Boolean.valueOf(h2.f3077c);
            rVar2.U(-413996661);
            boolean zI2 = rVar2.i(view) | ((i3 & 112) == 32) | rVar2.h(z2);
            Object objK2 = rVar2.K();
            if (zI2 || objK2 == obj) {
                objK2 = new E1.c() { // from class: Y1.X
                    @Override // E1.c
                    public final Object k(Object obj2) {
                        F1.j.e((J.L) obj2, "$this$DisposableEffect");
                        boolean z5 = h2.f3077c && z2;
                        View view2 = view;
                        view2.setKeepScreenOn(z5);
                        return new C0204a(view2, 2);
                    }
                };
                rVar2.e0(objK2);
            }
            rVar2.r(false);
            C0114d.d(boolValueOf, boolValueOf2, (E1.c) objK2, rVar2);
            AbstractC0480c.a(androidx.compose.foundation.layout.d.f4069c, null, false, R.f.b(-1012258359, new C0258r0(rVar, z2, z3, z4, context, aVar, h2, cVar), rVar2), rVar2, 3078);
            String str = (String) rVar.f3247f.getValue();
            if (str != null) {
                rVar2.U(218158929);
                boolean zI3 = rVar2.i(rVar);
                Object objK3 = rVar2.K();
                if (zI3 || objK3 == obj) {
                    objK3 = new Y(rVar, 0);
                    rVar2.e0(objK3);
                }
                rVar2.r(false);
                G.p0.a((E1.a) objK3, R.f.b(-924395179, new C0246l(rVar, 2, context), rVar2), null, R.f.b(599367443, new C0227b0(rVar, 2), rVar2), null, M.f3419c, R.f.b(-1409955920, new C0251n0(str, 1), rVar2), null, 0L, 0L, 0L, 0L, 0.0f, null, rVar2, 1772592, 0, 16276);
            }
        }
        C0152w0 c0152w0T = rVar2.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new Y1.Z(rVar, h2, cVar, aVar, aVar2, i2, 0);
        }
    }

    public static final long y(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final void z(W1.r rVar, Context context) {
        String strO0 = p053t1.l.o0(rVar.f3248g, "\n", null, null, new C(6), 30);
        Object systemService = context.getSystemService("clipboard");
        F1.j.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("tiramisu log", strO0));
    }

    public abstract void N(Throwable th);

    public abstract void O(p001a1.b bVar);

    public abstract void R();
}
