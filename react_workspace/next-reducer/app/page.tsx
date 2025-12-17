// users 에서 id를 전달 받아
// https://jsonplaceholder.typicode.com/users/id

import { useEffect, useState } from "react";
import axios from "axios";

// 가져와서 출력
type userProps = {
  idx: number;
};

// 실제 API에서 넘어오는 user 타입 정의
export interface userType {
  id: number;
  name: string;
  username: string;
  email: string;
  phone: string;
  website: string;
  // company?: { name: string }; // 필요하면 추가
}

async function getUser(idx: number) {
  try {
    const response = await axios.get(
      `https://jsonplaceholder.typicode.com/users/${idx}`
    );
    return response.data;
  } catch (error) {
    console.error(error);
    return null;
  }
}

export default function UserOne({ idx }: userProps) {
  const [user, setUser] = useState<userType | null>(null);

  useEffect(() => {
    const fetchUser = async () => {
      const tmp = await getUser(idx);
      setUser(tmp);
    };
    fetchUser();
  }, [idx]);

  if (!user) return <div>error...!</div>;

  return (
    <div>
      <ul className="m-5 border-2 p-4">
        <li>
          <h2 className="text-2xl font-bold">{user.name}</h2>
        </li>
        <li>
          <b>Username : {user.username}</b>
        </li>
        <li>
          <b>Email : {user.email}</b>
        </li>
        <li>
          <b>WebSite : {user.website}</b>
        </li>
        <li>
          <b>Phone : {user.phone}</b>
        </li>
        {/* <li><b>Company : {user.company?.name}</b></li> */}
      </ul>
    </div>
  );
}
