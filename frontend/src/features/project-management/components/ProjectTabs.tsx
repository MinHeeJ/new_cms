const tabs = ['일정','범위','인력','위험·이슈','산출물','변경요청'];
export function ProjectTabs(){return <div className="tabs" role="tablist" aria-label="프로젝트 관리 탭">{tabs.map((tab,index)=><button key={tab} className={`tab ${index===0?'active':''}`} role="tab" aria-selected={index===0}>{tab}</button>)}</div>}
