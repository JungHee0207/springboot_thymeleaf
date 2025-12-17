"use client";
import axios from "axios";
import { useReducer, useState } from "react";

export interface userType {
  id: number;
  username: string;
  name: string;
  email: string;
  phone: string;
  website: string;
}

interface stateType {
  loading: boolean;
  data: userType[] | null;
  error: string | null;
}

type Action =
  | { type: "LOADING" }
  | { type: "SUCCESS"; data: userType[] }
  | { type: "ERROR"; error: string };

function reducer(state: stateType, action: Action): stateType {
  switch (action.type) {
    case "LOADING":
      return {
        loading: true,
        data: null,
        error: null,
      };
    case "SUCCESS":
      return {
        loading: false,
        data: action.data,
        error: null,
      };
    case "ERROR":
      return {
        loading: false,
        data: null,
        error: action.error,
      };
    default:
      throw new Error(`Unhandled action type`);
  }
}

export default function User() {
  const [state, dispatch] = useReducer(reducer, {
    loading: false,
    data: null,
    error: null,
  });

  const [selectedId, setSelectedId] = useState<number | null>(null);

  const fetchUsers = async () => {
    try {
      dispatch({ type: "LOADING" });

      const response = await axios.get(
        "https://jsonplaceholder.typicode.com/users"
      );

      dispatch({ type: "SUCCESS", data: response.data });
    } catch (e: any) {
      dispatch({ type: "ERROR", error: e.message });
    }
  };

  const { loading, data: users, error } = state;

  if (loading) return <div>loading...</div>;
  if (error) return <div>error: {error}</div>;

  // ⭐ users 없음 → 불러오기 버튼만!
  if (!users) {
    return (
      <div className="flex flex-col min-h-screen items-center justify-center bg-zinc-50 dark:bg-black">
        <h1 className="text-xl mb-4">Users axios 예제</h1>

        <button
          className="bg-blue-500 text-white px-4 py-2 rounded"
          onClick={fetchUsers}
        >
          불러오기
        </button>
      </div>
    );
  }

  // ⭐ users 있음 → 리스트 출력
  return (
    <div className="flex flex-col min-h-screen items-center justify-start bg-zinc-50 dark:bg-black p-6">
      <h1 className="text-xl mb-4">Users List</h1>

      <ul className="w-full max-w-xl">
        {users.map((user) => (
          <li
            key={user.id}
            className="p-3 border rounded mb-2 cursor-pointer"
            onClick={() => setSelectedId(user.id)}
            style={{
              backgroundColor:
                selectedId === user.id ? "lightblue" : "transparent",
            }}
          >
            {user.username} ({user.name}) / {user.phone} : {user.website} (
            {user.email})
          </li>
        ))}
      </ul>
    </div>
  );
}
