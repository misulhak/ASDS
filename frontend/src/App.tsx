import { Routes, Route, Link } from 'react-router-dom';
import ProtagonistSetup from './components/ProtagonistSetup'; // 아까 만든 컴포넌트!
import StoryCanvas from './components/StoryCanvas';

// 모든 페이지에서 공통으로 사용할 레이아웃
const MainLayout = ({ children }: { children: React.ReactNode }) => (
    <div className="min-h-screen flex flex-col font-sans bg-[#F9F9FB] text-gray-700 selection:bg-egag-pink">
        <nav className="h-20 bg-white/70 backdrop-blur-lg border-b-4 border-dashed border-egag-pink flex items-center justify-between px-6 md:px-12 sticky top-0 z-50">
            <Link to="/" className="flex items-center gap-3 hover:scale-105 transition-transform">
                <div className="w-12 h-12 bg-egag-blue rounded-full flex items-center justify-center text-white font-black text-2xl shadow-inner">
                    📖
                </div>
                <span className="text-3xl font-black tracking-tight text-egag-blue drop-shadow-sm">알쏭달쏭</span>
            </Link>

            <div className="flex gap-4 md:gap-8 text-lg font-bold items-center">
                <Link to="/gallery" className="hover:text-egag-pink transition-colors hidden sm:block">전시회</Link>
                <Link to="/setup" className="bg-egag-pink hover:bg-[#F8BBD0] text-egag-dark px-6 py-2.5 rounded-full text-base font-black shadow-[0_4px_0_#F8BBD0] active:translate-y-1 active:shadow-none transition-all">
                    동화 만들기!
                </Link>
                <Link to="/login" className="text-sm font-bold text-gray-400 hover:text-egag-blue">로그인</Link>
            </div>
        </nav>

        <main className="flex-grow relative overflow-hidden">
            {/* 몽글몽글 배경 장식 */}
            <div className="absolute top-20 left-[-10%] w-72 h-72 bg-egag-pink/30 rounded-full blur-[100px] -z-10 animate-pulse" />
            <div className="absolute bottom-20 right-[-10%] w-96 h-96 bg-egag-blue/20 rounded-full blur-[120px] -z-10" />
            {children}
        </main>

        <footer className="py-10 text-center bg-white/40 border-t-2 border-egag-pink/30">
            <p className="text-lg font-bold text-gray-400 italic">✨ 내가 주인공이 되는 마법 동화, 알쏭달쏭 ✨</p>
            <p className="text-xs text-gray-300 mt-2">© 2026 AlssongDalssong. AI Interactive Story for Kids.</p>
        </footer>
    </div>
);

const Home = () => (
    <div className="flex flex-col items-center justify-center text-center py-20 md:py-32 px-6">
        <div className="mb-6 inline-block animate-bounce text-6xl md:text-7xl">🪄</div>

        <h2 className="text-5xl md:text-8xl font-black text-gray-800 leading-[1.1] mb-8 break-keep">
            우리가 만드는 <br />
            <span className="text-egag-blue drop-shadow-[4px_4px_0_white]">마법 같은 동화</span>
        </h2>

        <p className="text-gray-500 max-w-xl mb-12 font-bold text-xl md:text-2xl leading-relaxed break-keep">
            내가 주인공 설정을 짜면, AI 친구가 이야기를 들려줘요 ✨ <br />
            나만의 선택으로 '알쏭달쏭' 동화책을 완성해 볼까요?
        </p>

        <div className="flex flex-col sm:flex-row gap-6">
            <Link to="/setup" className="bg-egag-blue hover:bg-[#8E99CF] text-white px-12 py-5 rounded-[2.5rem] font-black text-2xl md:text-3xl shadow-[0_10px_0_#7E8AC4] active:translate-y-2 active:shadow-none transition-all">
                동화 시작하기! 🚀
            </Link>
            <Link to="/gallery" className="bg-white border-4 border-egag-pink text-egag-dark px-10 py-5 rounded-[2.5rem] font-black text-xl md:text-2xl hover:bg-egag-pink/10 transition-all">
                동화 나라 구경하기
            </Link>
        </div>
    </div>
);

function App() {
    return (
        <MainLayout>
            <Routes>
                <Route path="/" element={<Home />} />
                <Route path="/setup" element={<ProtagonistSetup />} />

                {/* [수정] 실제 동화 화면을 보여주는 컴포넌트를 연결합니다. */}
                <Route path="/canvas" element={<StoryCanvas />} />

                <Route path="/gallery" element={<div className="p-10 text-center text-2xl font-bold">친구들의 완성된 동화책 🌈</div>} />

                {/* 404 경로는 항상 가장 아래에 두는 것이 좋습니다. */}
                <Route path="*" element={<div className="p-20 text-center">어라? 길을 잃었어요! (404)</div>} />
            </Routes>
        </MainLayout>
    );
}

export default App;