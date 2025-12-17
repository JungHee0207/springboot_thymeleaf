import Diary from "../components/diary/diary";

export default function DiaryPage() {
  return (
    <div className="p-8">
      <h2 className="text-2xl font-bold mb-4">일기 목록</h2>
      <Diary />
    </div>
  );
}
